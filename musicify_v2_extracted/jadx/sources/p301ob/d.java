package p301ob;

import Zj.a;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.FpdiSession", f = "FpdiSession.kt", l = {BR.isCloudIdUniversal, 69}, m = "sign")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f67257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f67258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f67259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f67260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f67261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f67262f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, c cVar) {
        super(cVar);
        this.f67261e = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67260d = obj;
        this.f67262f |= Integer.MIN_VALUE;
        return this.f67261e.b(null, this);
    }
}
