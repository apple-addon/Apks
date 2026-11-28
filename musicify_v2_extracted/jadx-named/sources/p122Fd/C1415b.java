package p122Fd;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C10552D0;
import com.apple.android.music.C13447p0;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.library2.LibraryUpsellEpoxyController;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import com.apple.android.music.settings.fragment.C14798e;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p032Ba.C0304a0;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p064Ck.C0711q0;
import p083Dh.InterfaceC0873e;
import p112F3.C1255m;
import p143Gd.AbstractC1663v;
import p143Gd.C1645d;
import p187Ig.C2397b;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2745m4;
import p196J4.C2767q2;
import p196J4.C2775r4;
import p229Kg.C3317d;
import p229Kg.C3318e;
import p246Ld.C3502a;
import p422U3.C6597n;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p452Ve.InterfaceC7197g;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25713N;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: Fd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1415b implements C0549w.a, C2572G2.e, BinderC2721i4.f, C6597n.g.a, InterfaceC10411b0, InterfaceC0873e, InterfaceC7197g, InterfaceC10419e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4399a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4400b;

    public /* synthetic */ C1415b(C2775r4 c2775r4) {
        this.f4399a = 2;
        Bundle bundle = Bundle.EMPTY;
        this.f4400b = c2775r4;
    }

    @Override // p422U3.C6597n.g.a
    /* JADX INFO: renamed from: a */
    public C6809l0 mo2431a(int i10, C25713N c25713n, int[] iArr) {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        int i11 = 0;
        while (i11 < c25713n.f88472a) {
            int i12 = i10;
            C25713N c25713n2 = c25713n;
            aVar.m9111c(new C6597n.b(i12, c25713n2, i11, (C6597n.d) this.f4400b, iArr[i11]));
            i11++;
            i10 = i12;
            c25713n = c25713n2;
        }
        return aVar.m9128g();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C14798e c14798e = (C14798e) this.f4400b;
        c14798e.f50552g.m5112t((AbstractC10525l) obj, 30);
        c14798e.m18973u1();
    }

    /* JADX INFO: renamed from: b */
    public C1416c.b m2432b(C1416c.a aVar) throws IOException {
        C1416c c1416c = (C1416c) this.f4400b;
        c1416c.getClass();
        boolean zIsLoggable = Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4);
        URL url = aVar.f4408a;
        if (zIsLoggable) {
            String.format("Making request to: %s", url);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c1416c.f4407g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty(AppleHeaderName.UserAgent, "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", AppleHeaderName.ContentTypeGzip);
        httpURLConnection.setRequestProperty("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        httpURLConnection.setRequestProperty("Accept-Encoding", AppleHeaderName.ContentTypeGzip);
        String str = aVar.f4410c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    C0711q0 c0711q0 = c1416c.f4401a;
                    C1645d c1645d = aVar.f4409b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    C3317d c3317d = (C3317d) c0711q0.f2389a;
                    C3318e c3318e = new C3318e(bufferedWriter, c3317d.f11139a, c3317d.f11140b, c3317d.f11141c, c3317d.f11142d);
                    c3318e.m5201h(c1645d);
                    c3318e.m5203j();
                    c3318e.f11145b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4)) {
                        String.format("Status Code: %d", numValueOf);
                    }
                    C3502a.m5440a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    C3502a.m5440a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C1416c.b(responseCode, new URL(httpURLConnection.getHeaderField(PlayerHttpDataSource.LOCATION_HEADER)), 0L);
                    }
                    if (responseCode != 200) {
                        return new C1416c.b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = AppleHeaderName.ContentTypeGzip.equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C1416c.b bVar = new C1416c.b(responseCode, null, AbstractC1663v.m2793a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f5434a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th2) {
                            if (gZIPInputStream == null) {
                                throw th2;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        if (inputStream == null) {
                            throw th4;
                        }
                        try {
                            inputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        gZIPOutputStream.close();
                        throw th6;
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                        throw th6;
                    }
                }
            } catch (Throwable th8) {
                if (outputStream == null) {
                    throw th8;
                }
                try {
                    outputStream.close();
                    throw th8;
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                    throw th8;
                }
            }
        } catch (C2397b | IOException unused) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new C1416c.b(C13449BR.sidePadding, null, 0L);
        } catch (ConnectException | UnknownHostException unused2) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new C1416c.b(500, null, 0L);
        }
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4297e(i10, (C2775r4) this.f4400b, Bundle.EMPTY);
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(final C2572G2 c2572g2, final C2767q2.e eVar, final int i10) {
        switch (this.f4399a) {
            case 3:
                return c2572g2.m4227r(eVar, (C6809l0) this.f4400b);
            default:
                return BinderC2721i4.m4386j1(c2572g2, eVar, i10, (BinderC2721i4.f) this.f4400b, new InterfaceC0540o() { // from class: J4.e4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p047C3.InterfaceC0540o
                    public final void accept(Object obj) {
                        C2799v4 c2799v4;
                        try {
                            c2799v4 = (C2799v4) ((InterfaceFutureC8297q) obj).get();
                            C1255m.m2207u(c2799v4, "SessionResult must not be null");
                        } catch (InterruptedException | ExecutionException e10) {
                            C0550x.m1063h("Session operation failed", e10);
                            c2799v4 = new C2799v4(e10.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                        } catch (CancellationException e11) {
                            C0550x.m1063h("Session operation cancelled", e11);
                            c2799v4 = new C2799v4(1);
                        }
                        BinderC2721i4.m4384Q3(c2572g2, eVar, i10, c2799v4);
                    }
                });
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$24$lambda$23((NewPlaylistPageController) this.f4400b, (C10552D0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onRepeatModeChanged(((C2745m4) this.f4400b).f8906h);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        LibraryUpsellEpoxyController.buildModels$lambda$6$lambda$5((LibraryUpsellEpoxyController) this.f4400b, (C13447p0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((C0304a0) this.f4400b).invoke(obj);
    }

    public /* synthetic */ C1415b(Object obj, int i10) {
        this.f4399a = i10;
        this.f4400b = obj;
    }
}
