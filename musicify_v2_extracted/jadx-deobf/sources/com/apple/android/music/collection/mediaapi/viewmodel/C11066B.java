package com.apple.android.music.collection.mediaapi.viewmodel;

import android.os.Bundle;
import androidx.lifecycle.MediatorLiveData;
import bi.C10075n;
import com.apple.android.music.concerts.InterfaceC12256c;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p389Sb.C5944R3;
import p418U.InterfaceC6502E;
import p731k8.C19789f;
import p731k8.C19793g;
import p731k8.C19809k;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11066B implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40574a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40575b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40576c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40577d;

    public /* synthetic */ C11066B(Object obj, Object obj2, Object obj3, int i10) {
        this.f40574a = i10;
        this.f40575b = obj;
        this.f40576c = obj2;
        this.f40577d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String[] strArr;
        int i10;
        int i11;
        MediaEntity[] entities;
        Views views;
        switch (this.f40574a) {
            case 0:
                ((C19964F) this.f40575b).f64587a = obj;
                C19964F c19964f = (C19964F) this.f40576c;
                MediatorLiveData mediatorLiveData = (MediatorLiveData) this.f40577d;
                T t9 = c19964f.f64587a;
                if (t9 != 0 && obj != 0) {
                    mediatorLiveData.setValue(new Pair(t9, obj));
                }
                break;
            default:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                InterfaceC12256c interfaceC12256c = (InterfaceC12256c) this.f40575b;
                int i12 = 3;
                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-574597414, new C19793g(interfaceC12256c), true), 3);
                InterfaceC12256c.c cVar = (InterfaceC12256c.c) interfaceC12256c;
                Meta meta = cVar.f44084a.getMeta();
                String[] order = (meta == null || (views = meta.getViews()) == null) ? null : views.getOrder();
                if (order != null) {
                    int length = order.length;
                    int i13 = 0;
                    final int i14 = 0;
                    while (i13 < length) {
                        String str = order[i13];
                        int i15 = i14 + 1;
                        Map<String, Relationship> views2 = cVar.f44084a.getViews();
                        Relationship relationship = views2 != null ? views2.get(str) : null;
                        String title = relationship != null ? relationship.getTitle() : null;
                        List listM14379m0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14379m0(entities);
                        List list = listM14379m0;
                        if (list == null || list.isEmpty()) {
                            strArr = order;
                            i10 = i12;
                            i11 = length;
                        } else {
                            final InterfaceC21238q interfaceC21238q = (InterfaceC21238q) this.f40576c;
                            i11 = length;
                            strArr = order;
                            i10 = i12;
                            C5944R3.m8358a(LazyColumn, null, null, title, listM14379m0, str, null, 0, 0.0f, null, new InterfaceC21238q() { // from class: k8.e
                                @Override // p803oi.InterfaceC21238q
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    Integer num = (Integer) obj2;
                                    num.intValue();
                                    List entitiesInShelf = (List) obj3;
                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj4;
                                    C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                                    C19981l.m26525g(targetType, "targetType");
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("KEY_SHELF_INDEX", i14);
                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                    interfaceC21238q.invoke(num, entitiesInShelf, bundle);
                                    return Unit.f64582a;
                                }
                            }, new C19789f((InterfaceC21238q) this.f40577d, 0), 971);
                            InterfaceC6502E.m8744f(LazyColumn, null, C19809k.f64014a, i10);
                        }
                        i13++;
                        i12 = i10;
                        i14 = i15;
                        length = i11;
                        order = strArr;
                        cVar = cVar;
                    }
                }
                break;
        }
        return Unit.f64582a;
    }
}
