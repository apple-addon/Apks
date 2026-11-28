package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.HomeMediaProvider", m24904f = "HomeMediaProvider.kt", m24905l = {113, 114, C13449BR.hasCollab}, m24906m = "provideChildrenForHome")
public final class C9827h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9828i f35827a;

    /* JADX INFO: renamed from: b */
    public List f35828b;

    /* JADX INFO: renamed from: c */
    public ArrayList f35829c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f35830d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9828i f35831e;

    /* JADX INFO: renamed from: f */
    public int f35832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9827h(C9828i c9828i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35831e = c9828i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35830d = obj;
        this.f35832f |= Integer.MIN_VALUE;
        return this.f35831e.m14164f(0, this, null);
    }
}
