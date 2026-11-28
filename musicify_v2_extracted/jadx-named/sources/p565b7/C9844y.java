package p565b7;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {327, 326}, m24906m = "provideChildrenForLibrarySongs")
public final class C9844y extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f35923a;

    /* JADX INFO: renamed from: b */
    public C9797B f35924b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35925c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9797B f35926d;

    /* JADX INFO: renamed from: e */
    public int f35927e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9844y(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35926d = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35925c = obj;
        this.f35927e |= Integer.MIN_VALUE;
        return this.f35926d.m14127p(null, null, false, this);
    }
}
