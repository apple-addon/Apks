package p796ob;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: ob.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.FpdiSession", m24904f = "FpdiSession.kt", m24905l = {C13449BR.isCloudIdUniversal, 69}, m24906m = "sign")
public final class C21171d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21169b f68932a;

    /* JADX INFO: renamed from: b */
    public byte[] f68933b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8346a f68934c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f68935d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21169b f68936e;

    /* JADX INFO: renamed from: f */
    public int f68937f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21171d(C21169b c21169b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68936e = c21169b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68935d = obj;
        this.f68937f |= Integer.MIN_VALUE;
        return this.f68936e.m27864b(null, this);
    }
}
