package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import com.bumptech.glide.EnumC16271g;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p000A.C0001b;
import p183Ic.C2360e;
import p183Ic.EnumC2356a;
import p306Oc.C4453j;
import p622ed.C18270c;
import p622ed.C18275h;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16291j implements InterfaceC16285d<InputStream> {

    /* JADX INFO: renamed from: a */
    public final C4453j f53857a;

    /* JADX INFO: renamed from: b */
    public final int f53858b;

    /* JADX INFO: renamed from: c */
    public HttpURLConnection f53859c;

    /* JADX INFO: renamed from: d */
    public InputStream f53860d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f53861e;

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    public C16291j(C4453j c4453j, int i10) {
        this.f53857a = c4453j;
        this.f53858b = i10;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: a */
    public final Class<InputStream> mo3227a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: b */
    public final void mo3228b() {
        InputStream inputStream = this.f53860d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f53859c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f53859c = null;
    }

    /* JADX INFO: renamed from: c */
    public final InputStream m20125c(URL url, int i10, URL url2, Map<String, String> map) throws C2360e {
        int responseCode;
        int responseCode2 = -1;
        if (i10 >= 5) {
            throw new C2360e(-1, null, "Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new C2360e(-1, null, "In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            int i11 = this.f53858b;
            httpURLConnection.setConnectTimeout(i11);
            httpURLConnection.setReadTimeout(i11);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f53859c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f53860d = this.f53859c.getInputStream();
                if (this.f53861e) {
                    return null;
                }
                try {
                    responseCode = this.f53859c.getResponseCode();
                } catch (IOException unused2) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                    responseCode = -1;
                }
                int i12 = responseCode / 100;
                if (i12 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f53859c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f53860d = new C18270c(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                httpURLConnection2.getContentEncoding();
                            }
                            this.f53860d = httpURLConnection2.getInputStream();
                        }
                        return this.f53860d;
                    } catch (IOException e10) {
                        try {
                            responseCode2 = httpURLConnection2.getResponseCode();
                        } catch (IOException unused3) {
                            Log.isLoggable("HttpUrlFetcher", 3);
                        }
                        throw new C2360e(responseCode2, e10, "Failed to obtain InputStream");
                    }
                }
                if (i12 != 3) {
                    if (responseCode == -1) {
                        throw new C2360e(responseCode, null, "Http request failed");
                    }
                    try {
                        throw new C2360e(responseCode, null, this.f53859c.getResponseMessage());
                    } catch (IOException e11) {
                        throw new C2360e(responseCode, e11, "Failed to get a response message");
                    }
                }
                String headerField = this.f53859c.getHeaderField(PlayerHttpDataSource.LOCATION_HEADER);
                if (TextUtils.isEmpty(headerField)) {
                    throw new C2360e(responseCode, null, "Received empty or null redirect url");
                }
                try {
                    URL url3 = new URL(url, headerField);
                    mo3228b();
                    return m20125c(url3, i10 + 1, url, map);
                } catch (MalformedURLException e12) {
                    throw new C2360e(responseCode, e12, C0001b.m5e("Bad redirect url: ", headerField));
                }
            } catch (IOException e13) {
                try {
                    responseCode2 = this.f53859c.getResponseCode();
                } catch (IOException unused4) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                }
                throw new C2360e(responseCode2, e13, "Failed to connect or obtain data");
            }
        } catch (IOException e14) {
            throw new C2360e(0, e14, "URL.openConnection threw");
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    public final void cancel() {
        this.f53861e = true;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: d */
    public final EnumC2356a mo3229d() {
        return EnumC2356a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: e */
    public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super InputStream> aVar) {
        C4453j c4453j = this.f53857a;
        int i10 = C18275h.f58749a;
        SystemClock.elapsedRealtimeNanos();
        try {
            if (c4453j.f15144f == null) {
                c4453j.f15144f = new URL(c4453j.m6784d());
            }
            aVar.mo5121f(m20125c(c4453j.f15144f, 0, null, c4453j.f15140b.m6787b()));
        } catch (IOException e10) {
            Log.isLoggable("HttpUrlFetcher", 3);
            aVar.mo5120c(e10);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
