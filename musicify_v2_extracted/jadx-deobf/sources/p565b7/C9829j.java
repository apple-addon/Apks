package p565b7;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {552}, m24906m = "checkLibraryForDownloads")
public final class C9829j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f35839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9797B f35840b;

    /* JADX INFO: renamed from: c */
    public int f35841c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9829j(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35840b = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35839a = obj;
        this.f35841c |= Integer.MIN_VALUE;
        return this.f35840b.m14112a(null, this);
    }
}
