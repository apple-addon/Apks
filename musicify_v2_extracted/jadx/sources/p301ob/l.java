package p301ob;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.MescalUtils", f = "MescalUtils.kt", l = {53, 58}, m = "sign")
public final class l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f67298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f67299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f67300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f67301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67302e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e eVar, c cVar) {
        super(cVar);
        this.f67301d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67300c = obj;
        this.f67302e |= Integer.MIN_VALUE;
        return this.f67301d.g(null, this);
    }
}
