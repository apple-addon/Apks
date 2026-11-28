package p371Re;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import ne.C20856m;

/* JADX INFO: renamed from: Re.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5345r0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5351s0 f18314a;

    /* JADX INFO: renamed from: b */
    public final int f18315b;

    /* JADX INFO: renamed from: c */
    public final IOException f18316c;

    /* JADX INFO: renamed from: d */
    public final byte[] f18317d;

    /* JADX INFO: renamed from: e */
    public final String f18318e;

    /* JADX INFO: renamed from: f */
    public final Map<String, List<String>> f18319f;

    public RunnableC5345r0(String str, InterfaceC5351s0 interfaceC5351s0, int i10, IOException iOException, byte[] bArr, Map map) {
        C20856m.m27427h(interfaceC5351s0);
        this.f18314a = interfaceC5351s0;
        this.f18315b = i10;
        this.f18316c = iOException;
        this.f18317d = bArr;
        this.f18318e = str;
        this.f18319f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18314a.mo1682a(this.f18318e, this.f18315b, this.f18316c, this.f18317d, this.f18319f);
    }
}
