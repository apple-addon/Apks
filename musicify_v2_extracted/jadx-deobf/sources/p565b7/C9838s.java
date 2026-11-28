package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.sidePadding, 401, 402, C13449BR.skipTopPadding}, m24906m = "provideChildrenForDownloadsLink")
public final class C9838s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9797B f35887a;

    /* JADX INFO: renamed from: b */
    public List f35888b;

    /* JADX INFO: renamed from: c */
    public String f35889c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f35890d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9797B f35891e;

    /* JADX INFO: renamed from: f */
    public int f35892f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9838s(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35891e = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35890d = obj;
        this.f35892f |= Integer.MIN_VALUE;
        return this.f35891e.m14121j(null, 0, null, this);
    }
}
