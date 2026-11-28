package p565b7;

import com.apple.android.medialibrary.results.AbstractC10525l;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import p987z3.C25746y;

/* JADX INFO: renamed from: b7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {505}, m24906m = "convertLibraryItems")
public final class C9832m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9797B f35848a;

    /* JADX INFO: renamed from: b */
    public AbstractC10525l f35849b;

    /* JADX INFO: renamed from: c */
    public List f35850c;

    /* JADX INFO: renamed from: d */
    public C25746y.a f35851d;

    /* JADX INFO: renamed from: e */
    public ArrayList f35852e;

    /* JADX INFO: renamed from: f */
    public ArrayList f35853f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f35854g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9797B f35855h;

    /* JADX INFO: renamed from: j */
    public int f35856j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9832m(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35855h = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35854g = obj;
        this.f35856j |= Integer.MIN_VALUE;
        return this.f35855h.m14115d(null, null, 0, null, this);
    }
}
