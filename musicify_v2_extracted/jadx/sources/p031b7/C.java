package p031b7;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.MediaItemGenerator", f = "MediaItemGenerator.kt", l = {124}, m = "convertMediaEntities")
public final class C extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H f35114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f35115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f35116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f35117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f35118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f35119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H f35120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35121h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(H h3, c cVar) {
        super(cVar);
        this.f35120g = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35119f = obj;
        this.f35121h |= Integer.MIN_VALUE;
        return this.f35120g.c(null, null, null, this);
    }
}
