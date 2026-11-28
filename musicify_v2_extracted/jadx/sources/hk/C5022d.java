package hk;

import p082de.AbstractC4927f;

/* JADX INFO: renamed from: hk.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5022d extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ik.c f59340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC5023e f59341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f59342d;

    public C5022d(AbstractC5023e abstractC5023e, String str) {
        super(16);
        this.f59341c = abstractC5023e;
        this.f59342d = str;
        this.f59340b = abstractC5023e.f59343b.f58901b;
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void T(long j10) {
        h1(Long.toUnsignedString(j10));
    }

    @Override // ek.c, ek.a, ek.d
    public final AbstractC4927f a() {
        return this.f59340b;
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void f0(short s10) {
        h1(String.valueOf(s10 & 65535));
    }

    public final void h1(String s10) {
        kotlin.jvm.internal.l.g(s10, "s");
        this.f59341c.F(new gk.t(s10, false, null), this.f59342d);
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void w(byte b10) {
        h1(String.valueOf(b10 & 255));
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void x0(int i10) {
        h1(Integer.toUnsignedString(i10));
    }
}
