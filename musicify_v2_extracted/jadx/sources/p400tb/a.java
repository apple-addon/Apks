package p400tb;

import com.apple.android.music.storeapi.modelprivate.Request;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.operations.AMOperation$Builder$build$1", f = "AMOperation.kt", l = {105}, m = "buildRequest")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f76176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Request.Builder f76177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f76178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f76179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f76180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f76181f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, c cVar) {
        super(cVar);
        this.f76180e = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f76179d = obj;
        this.f76181f |= Integer.MIN_VALUE;
        return this.f76180e.d(null, this);
    }
}
