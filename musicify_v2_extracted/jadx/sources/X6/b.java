package X6;

import Nj.C1722s;
import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.account.AccountCoordinator", f = "AccountCoordinator.kt", l = {224, 87, 94, 99, 115, 115, 115}, m = "signIn")
public final class b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f25848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f25849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f25850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1722s f25851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Zj.c f25852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f25855h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f25856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25857k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, p150gi.c cVar) {
        super(cVar);
        this.f25856j = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f25855h = obj;
        this.f25857k |= Integer.MIN_VALUE;
        return this.f25856j.b(null, null, this);
    }
}
