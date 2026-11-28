package p031b7;

import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {327, 326}, m = "provideChildrenForLibrarySongs")
public final class C3086y extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f35376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f35377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f35379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35380e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3086y(B b10, c cVar) {
        super(cVar);
        this.f35379d = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35378c = obj;
        this.f35380e |= Integer.MIN_VALUE;
        return this.f35379d.p(null, null, false, this);
    }
}
