package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.textColorOverride, C13449BR.textColor}, m24906m = "provideChildrenForLibraryPlaylists")
public final class C9842w extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f35912a;

    /* JADX INFO: renamed from: b */
    public C9797B f35913b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35914c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9797B f35915d;

    /* JADX INFO: renamed from: e */
    public int f35916e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9842w(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35915d = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35914c = obj;
        this.f35916e |= Integer.MIN_VALUE;
        return this.f35915d.m14125n(null, null, false, this);
    }
}
