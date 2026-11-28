package hk;

import java.util.LinkedHashMap;
import p020ai.AbstractC2822b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {24}, m = "readObject")
public final class P extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2822b f59291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Q f59292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f59293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f59294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f59295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f59296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59297g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Q q2, p150gi.a aVar) {
        super(aVar);
        this.f59296f = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f59295e = obj;
        this.f59297g |= Integer.MIN_VALUE;
        return Q.a(this.f59296f, null, this);
    }
}
