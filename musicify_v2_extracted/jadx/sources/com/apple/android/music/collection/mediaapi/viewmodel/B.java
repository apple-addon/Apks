package com.apple.android.music.collection.mediaapi.viewmodel;

import Sb.R3;
import U.E;
import android.os.Bundle;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p221k8.C5185f;
import p221k8.C5188g;
import p221k8.C5200k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39399d;

    public /* synthetic */ B(Object obj, Object obj2, Object obj3, int i10) {
        this.f39396a = i10;
        this.f39397b = obj;
        this.f39398c = obj2;
        this.f39399d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String[] strArr;
        int i10;
        int i11;
        MediaEntity[] entities;
        Views views;
        switch (this.f39396a) {
            case 0:
                ((F) this.f39397b).f62969a = obj;
                F f10 = (F) this.f39398c;
                MediatorLiveData mediatorLiveData = (MediatorLiveData) this.f39399d;
                T t9 = f10.f62969a;
                if (t9 != 0 && obj != 0) {
                    mediatorLiveData.setValue(new Pair(t9, obj));
                }
                break;
            default:
                E LazyColumn = (E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                com.apple.android.music.concerts.c cVar = (com.apple.android.music.concerts.c) this.f39397b;
                int i12 = 3;
                E.f(LazyColumn, null, new H0.h(-574597414, new C5188g(cVar), true), 3);
                com.apple.android.music.concerts.c.C0512c c0512c = (com.apple.android.music.concerts.c.C0512c) cVar;
                Meta meta = c0512c.f42877a.getMeta();
                String[] order = (meta == null || (views = meta.getViews()) == null) ? null : views.getOrder();
                if (order != null) {
                    int length = order.length;
                    int i13 = 0;
                    final int i14 = 0;
                    while (i13 < length) {
                        String str = order[i13];
                        int i15 = i14 + 1;
                        Map<String, Relationship> views2 = c0512c.f42877a.getViews();
                        Relationship relationship = views2 != null ? views2.get(str) : null;
                        String title = relationship != null ? relationship.getTitle() : null;
                        List listM0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : p042bi.n.m0(entities);
                        List list = listM0;
                        if (list == null || list.isEmpty()) {
                            strArr = order;
                            i10 = i12;
                            i11 = length;
                        } else {
                            final p308oi.q qVar = (p308oi.q) this.f39398c;
                            i11 = length;
                            strArr = order;
                            i10 = i12;
                            R3.a(LazyColumn, null, null, title, listM0, str, null, 0, 0.0f, null, new p308oi.q() { // from class: k8.e
                                @Override // p308oi.q
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    Integer num = (Integer) obj2;
                                    num.intValue();
                                    List entitiesInShelf = (List) obj3;
                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj4;
                                    l.g(entitiesInShelf, "entitiesInShelf");
                                    l.g(targetType, "targetType");
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("KEY_SHELF_INDEX", i14);
                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                    qVar.invoke(num, entitiesInShelf, bundle);
                                    return Unit.f62964a;
                                }
                            }, new C5185f((p308oi.q) this.f39399d, 0), 971);
                            E.f(LazyColumn, null, C5200k.f62400a, i10);
                        }
                        i13++;
                        i12 = i10;
                        i14 = i15;
                        length = i11;
                        order = strArr;
                        c0512c = c0512c;
                    }
                }
                break;
        }
        return Unit.f62964a;
    }
}
