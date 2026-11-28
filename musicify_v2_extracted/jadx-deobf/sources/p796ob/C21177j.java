package p796ob;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ob.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.MescalUtils", m24904f = "MescalUtils.kt", m24905l = {39, 44}, m24906m = "primeSession")
public final class C21177j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f68962a;

    /* JADX INFO: renamed from: b */
    public C21172e.a f68963b;

    /* JADX INFO: renamed from: c */
    public byte[] f68964c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f68965d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21172e f68966e;

    /* JADX INFO: renamed from: f */
    public int f68967f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21177j(C21172e c21172e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68966e = c21172e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68965d = obj;
        this.f68967f |= Integer.MIN_VALUE;
        return this.f68966e.m27871e(null, null, this);
    }
}
