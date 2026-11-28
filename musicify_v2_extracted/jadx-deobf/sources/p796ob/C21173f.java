package p796ob;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: ob.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.MescalUtils", m24904f = "MescalUtils.kt", m24905l = {C13449BR.showDescription, 88}, m24906m = "ensureEstablishedSession")
public final class C21173f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21172e f68942a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8346a f68943b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f68944c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21172e f68945d;

    /* JADX INFO: renamed from: e */
    public int f68946e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21173f(C21172e c21172e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68945d = c21172e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68944c = obj;
        this.f68946e |= Integer.MIN_VALUE;
        C8348c c8348c = C21172e.f68938d;
        return this.f68945d.m27867a(this);
    }
}
