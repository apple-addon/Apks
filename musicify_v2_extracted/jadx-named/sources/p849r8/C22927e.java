package p849r8;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: r8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe", m24904f = "FpdiHealthProbe.kt", m24905l = {108, 112}, m24906m = "run")
public final class C22927e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C22923a f76577a;

    /* JADX INFO: renamed from: b */
    public Context f76578b;

    /* JADX INFO: renamed from: c */
    public String f76579c;

    /* JADX INFO: renamed from: d */
    public String f76580d;

    /* JADX INFO: renamed from: e */
    public String f76581e;

    /* JADX INFO: renamed from: f */
    public long f76582f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f76583g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C22923a f76584h;

    /* JADX INFO: renamed from: j */
    public int f76585j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22927e(C22923a c22923a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f76584h = c22923a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f76583g = obj;
        this.f76585j |= Integer.MIN_VALUE;
        return C22923a.m29259a(this.f76584h, null, null, this);
    }
}
