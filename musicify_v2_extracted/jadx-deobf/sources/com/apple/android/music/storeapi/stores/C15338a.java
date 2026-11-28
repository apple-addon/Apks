package com.apple.android.music.storeapi.stores;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.storeapi.model.Bag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15338a implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f51963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f51964b;

    public /* synthetic */ C15338a(Object obj, int i10) {
        this.f51963a = i10;
        this.f51964b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51963a) {
            case 0:
                return ConfigurationStore._init_$lambda$0((ConfigurationStore) this.f51964b, (Bag) obj, (Context) obj2);
            default:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                ((InterfaceC21238q) this.f51964b).invoke(num, entitiesInShelf, new Bundle());
                return Unit.f64582a;
        }
    }
}
