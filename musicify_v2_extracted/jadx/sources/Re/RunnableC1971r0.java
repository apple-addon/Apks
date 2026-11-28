package Re;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1971r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1976s0 f18079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IOException f18081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f18082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, List<String>> f18084f;

    public RunnableC1971r0(String str, InterfaceC1976s0 interfaceC1976s0, int i10, IOException iOException, byte[] bArr, Map map) {
        C5538m.h(interfaceC1976s0);
        this.f18079a = interfaceC1976s0;
        this.f18080b = i10;
        this.f18081c = iOException;
        this.f18082d = bArr;
        this.f18083e = str;
        this.f18084f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18079a.a(this.f18083e, this.f18080b, this.f18081c, this.f18082d, this.f18084f);
    }
}
