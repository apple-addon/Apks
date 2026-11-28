package hk;

import de.AbstractC18125f;
import kotlin.jvm.internal.C19981l;
import p660gk.C18825t;
import p700ik.C19249c;

/* JADX INFO: renamed from: hk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18998d extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final C19249c f60902b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18999e f60903c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f60904d;

    public C18998d(AbstractC18999e abstractC18999e, String str) {
        super(16);
        this.f60903c = abstractC18999e;
        this.f60904d = str;
        this.f60902b = abstractC18999e.f60905b.f60461b;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: T */
    public final void mo3432T(long j10) {
        m25230h1(Long.toUnsignedString(j10));
    }

    @Override // p627ek.InterfaceC18340c, p627ek.InterfaceC18338a, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: a */
    public final AbstractC18125f mo24450a() {
        return this.f60902b;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: f0 */
    public final void mo3439f0(short s10) {
        m25230h1(String.valueOf(s10 & 65535));
    }

    /* JADX INFO: renamed from: h1 */
    public final void m25230h1(String s10) {
        C19981l.m26525g(s10, "s");
        this.f60903c.mo25173F(new C18825t(s10, false, null), this.f60904d);
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: w */
    public final void mo3459w(byte b10) {
        m25230h1(String.valueOf(b10 & 255));
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: x0 */
    public final void mo3461x0(int i10) {
        m25230h1(Integer.toUnsignedString(i10));
    }
}
