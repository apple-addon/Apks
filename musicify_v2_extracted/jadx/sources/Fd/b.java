package Fd;

import Ba.a0;
import C3.C1004w;
import C3.C1005x;
import C3.InterfaceC0997o;
import Ck.q0;
import Dh.e;
import Gd.v;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import J4.m4;
import J4.r4;
import U3.n;
import Uf.E;
import Uf.l0;
import Ve.g;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.e0;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.C3844p0;
import com.apple.android.music.D0;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.library2.LibraryUpsellEpoxyController;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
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
import p509z3.F;
import p509z3.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements C1004w.a, G2.e, i4.f, n.g.a, b0, e, g, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4380b;

    public /* synthetic */ b(r4 r4Var) {
        this.f4379a = 2;
        Bundle bundle = Bundle.EMPTY;
        this.f4380b = r4Var;
    }

    @Override // U3.n.g.a
    public l0 a(int i10, N n10, int[] iArr) {
        E.b bVar = E.f22670b;
        E.a aVar = new E.a();
        int i11 = 0;
        while (i11 < n10.f86550a) {
            int i12 = i10;
            N n11 = n10;
            aVar.c(new n.b(i12, n11, i11, (n.d) this.f4380b, iArr[i11]));
            i11++;
            i10 = i12;
            n10 = n11;
        }
        return aVar.g();
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.music.settings.fragment.e eVar = (com.apple.android.music.settings.fragment.e) this.f4380b;
        eVar.f49185g.t((l) obj, 30);
        eVar.u1();
    }

    public c.b b(c.a aVar) throws IOException {
        c cVar = (c) this.f4380b;
        cVar.getClass();
        boolean zIsLoggable = Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4);
        URL url = aVar.f4388a;
        if (zIsLoggable) {
            String.format("Making request to: %s", url);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(cVar.f4387g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty(AppleHeaderName.UserAgent, "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", AppleHeaderName.ContentTypeGzip);
        httpURLConnection.setRequestProperty("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        httpURLConnection.setRequestProperty("Accept-Encoding", AppleHeaderName.ContentTypeGzip);
        String str = aVar.f4390c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    q0 q0Var = cVar.f4381a;
                    Gd.d dVar = aVar.f4389b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    Kg.d dVar2 = (Kg.d) q0Var.f2390a;
                    Kg.e eVar = new Kg.e(bufferedWriter, dVar2.f11014a, dVar2.f11015b, dVar2.f11016c, dVar2.f11017d);
                    eVar.h(dVar);
                    eVar.j();
                    eVar.f11020b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4)) {
                        String.format("Status Code: %d", numValueOf);
                    }
                    Ld.a.a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    Ld.a.a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new c.b(responseCode, new URL(httpURLConnection.getHeaderField(PlayerHttpDataSource.LOCATION_HEADER)), 0L);
                    }
                    if (responseCode != 200) {
                        return new c.b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = AppleHeaderName.ContentTypeGzip.equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            c.b bVar = new c.b(responseCode, null, v.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f5393a);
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
        } catch (Ig.b | IOException unused) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new c.b(BR.sidePadding, null, 0L);
        } catch (ConnectException | UnknownHostException unused2) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new c.b(500, null, 0L);
        }
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) throws RemoteException {
        dVar.e(i10, (r4) this.f4380b, Bundle.EMPTY);
    }

    @Override // J4.i4.f
    public Object g(final G2 g10, final C1452q2.e eVar, final int i10) {
        switch (this.f4379a) {
            case 3:
                return g10.r(eVar, (l0) this.f4380b);
            default:
                return i4.j1(g10, eVar, i10, (i4.f) this.f4380b, new InterfaceC0997o() { // from class: J4.e4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // C3.InterfaceC0997o
                    public final void accept(Object obj) {
                        v4 v4Var;
                        try {
                            v4Var = (v4) ((Zf.q) obj).get();
                            F3.m.u(v4Var, "SessionResult must not be null");
                        } catch (InterruptedException | ExecutionException e10) {
                            C1005x.h("Session operation failed", e10);
                            v4Var = new v4(e10.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                        } catch (CancellationException e11) {
                            C1005x.h("Session operation cancelled", e11);
                            v4Var = new v4(1);
                        }
                        i4.Q3(g10, eVar, i10, v4Var);
                    }
                });
        }
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$24$lambda$23((NewPlaylistPageController) this.f4380b, (D0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onRepeatModeChanged(((m4) this.f4380b).f8804h);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        LibraryUpsellEpoxyController.buildModels$lambda$6$lambda$5((LibraryUpsellEpoxyController) this.f4380b, (C3844p0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((a0) this.f4380b).invoke(obj);
    }

    public /* synthetic */ b(Object obj, int i10) {
        this.f4379a = i10;
        this.f4380b = obj;
    }
}
