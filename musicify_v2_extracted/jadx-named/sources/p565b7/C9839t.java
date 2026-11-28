package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b7.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {54, 55, 56, 141, 144, C13449BR.forceLyricsButtonEnabled, C13449BR.friendsSetting, C13449BR.gradientColorOverride}, m24906m = "provideChildrenForLibrary")
public final class C9839t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9797B f35893a;

    /* JADX INFO: renamed from: b */
    public List f35894b;

    /* JADX INFO: renamed from: c */
    public Object f35895c;

    /* JADX INFO: renamed from: d */
    public ArrayList f35896d;

    /* JADX INFO: renamed from: e */
    public boolean f35897e;

    /* JADX INFO: renamed from: f */
    public boolean f35898f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f35899g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9797B f35900h;

    /* JADX INFO: renamed from: j */
    public int f35901j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9839t(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35900h = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35899g = obj;
        this.f35901j |= Integer.MIN_VALUE;
        return this.f35900h.m14122k(0, this, null);
    }
}
