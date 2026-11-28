package com.apple.android.music.storeapi.stores;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.storeapi.model.Bag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50593b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f50592a = i10;
        this.f50593b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50592a) {
            case 0:
                return ConfigurationStore._init_$lambda$0((ConfigurationStore) this.f50593b, (Bag) obj, (Context) obj2);
            default:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                l.g(entitiesInShelf, "entitiesInShelf");
                ((q) this.f50593b).invoke(num, entitiesInShelf, new Bundle());
                return Unit.f62964a;
        }
    }
}
