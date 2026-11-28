package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.j f52441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpURLConnection f52443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStream f52444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f52445e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    public j(Oc.j jVar, int i10) {
        this.f52441a = jVar;
        this.f52442b = i10;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        InputStream inputStream = this.f52444d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f52443c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f52443c = null;
    }

    public final InputStream c(URL url, int i10, URL url2, Map<String, String> map) throws Ic.e {
        int responseCode;
        int responseCode2 = -1;
        if (i10 >= 5) {
            throw new Ic.e(-1, null, "Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new Ic.e(-1, null, "In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            int i11 = this.f52442b;
            httpURLConnection.setConnectTimeout(i11);
            httpURLConnection.setReadTimeout(i11);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f52443c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f52444d = this.f52443c.getInputStream();
                if (this.f52445e) {
                    return null;
                }
                try {
                    responseCode = this.f52443c.getResponseCode();
                } catch (IOException unused2) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                    responseCode = -1;
                }
                int i12 = responseCode / 100;
                if (i12 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f52443c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f52444d = new p103ed.c(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                httpURLConnection2.getContentEncoding();
                            }
                            this.f52444d = httpURLConnection2.getInputStream();
                        }
                        return this.f52444d;
                    } catch (IOException e10) {
                        try {
                            responseCode2 = httpURLConnection2.getResponseCode();
                        } catch (IOException unused3) {
                            Log.isLoggable("HttpUrlFetcher", 3);
                        }
                        throw new Ic.e(responseCode2, e10, "Failed to obtain InputStream");
                    }
                }
                if (i12 != 3) {
                    if (responseCode == -1) {
                        throw new Ic.e(responseCode, null, "Http request failed");
                    }
                    try {
                        throw new Ic.e(responseCode, null, this.f52443c.getResponseMessage());
                    } catch (IOException e11) {
                        throw new Ic.e(responseCode, e11, "Failed to get a response message");
                    }
                }
                String headerField = this.f52443c.getHeaderField(PlayerHttpDataSource.LOCATION_HEADER);
                if (TextUtils.isEmpty(headerField)) {
                    throw new Ic.e(responseCode, null, "Received empty or null redirect url");
                }
                try {
                    URL url3 = new URL(url, headerField);
                    b();
                    return c(url3, i10 + 1, url, map);
                } catch (MalformedURLException e12) {
                    throw new Ic.e(responseCode, e12, A.b.e("Bad redirect url: ", headerField));
                }
            } catch (IOException e13) {
                try {
                    responseCode2 = this.f52443c.getResponseCode();
                } catch (IOException unused4) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                }
                throw new Ic.e(responseCode2, e13, "Failed to connect or obtain data");
            }
        } catch (IOException e14) {
            throw new Ic.e(0, e14, "URL.openConnection threw");
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        this.f52445e = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
        return Ic.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.g gVar, d.a<? super InputStream> aVar) {
        Oc.j jVar = this.f52441a;
        int i10 = p103ed.h.f57232a;
        SystemClock.elapsedRealtimeNanos();
        try {
            if (jVar.f14955f == null) {
                jVar.f14955f = new URL(jVar.d());
            }
            aVar.f(c(jVar.f14955f, 0, null, jVar.f14951b.b()));
        } catch (IOException e10) {
            Log.isLoggable("HttpUrlFetcher", 3);
            aVar.c(e10);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
