package p565b7;

import com.apple.android.medialibrary.library.MediaLibrary;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import p259M6.C3651d;

/* JADX INFO: renamed from: b7.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {478, 484}, m24906m = "getArtworkUrlsFromLibrary")
public final class C9835p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public MediaLibrary f35865a;

    /* JADX INFO: renamed from: b */
    public Object f35866b;

    /* JADX INFO: renamed from: c */
    public Collection f35867c;

    /* JADX INFO: renamed from: d */
    public Iterator f35868d;

    /* JADX INFO: renamed from: e */
    public C3651d f35869e;

    /* JADX INFO: renamed from: f */
    public Collection f35870f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f35871g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9797B f35872h;

    /* JADX INFO: renamed from: j */
    public int f35873j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9835p(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35872h = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35871g = obj;
        this.f35873j |= Integer.MIN_VALUE;
        return this.f35872h.m14118g(null, this);
    }
}
