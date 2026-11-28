package p031b7;

import com.apple.android.medialibrary.results.l;
import java.util.ArrayList;
import java.util.List;
import p150gi.c;
import p150gi.e;
import p509z3.y;

/* JADX INFO: renamed from: b7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {505}, m = "convertLibraryItems")
public final class C3075m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f35301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f35302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f35303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y.a f35304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f35305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f35306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f35307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ B f35308h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35309j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3075m(B b10, c cVar) {
        super(cVar);
        this.f35308h = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35307g = obj;
        this.f35309j |= Integer.MIN_VALUE;
        return this.f35308h.d(null, null, 0, null, this);
    }
}
