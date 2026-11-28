package p749l9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: l9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mapapi.token.MapApiTokenProviderImpl", m24904f = "MapApiTokenProviderImpl.kt", m24905l = {C13449BR.duration}, m24906m = "getAccessToken")
public final class C20136a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f65078a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20137b f65079b;

    /* JADX INFO: renamed from: c */
    public int f65080c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20136a(C20137b c20137b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f65079b = c20137b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f65078a = obj;
        this.f65080c |= Integer.MIN_VALUE;
        return this.f65079b.m26668a(this);
    }
}
