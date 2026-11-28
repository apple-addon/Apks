package p565b7;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.pointerHeight, C13449BR.popular, 389}, m24906m = "provideChildrenForDownloads")
public final class C9837r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9797B f35879a;

    /* JADX INFO: renamed from: b */
    public List f35880b;

    /* JADX INFO: renamed from: c */
    public MediaLibrary f35881c;

    /* JADX INFO: renamed from: d */
    public int f35882d;

    /* JADX INFO: renamed from: e */
    public boolean f35883e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f35884f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9797B f35885g;

    /* JADX INFO: renamed from: h */
    public int f35886h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9837r(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35885g = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35884f = obj;
        this.f35886h |= Integer.MIN_VALUE;
        return this.f35885g.m14120i(null, 0, null, this);
    }
}
