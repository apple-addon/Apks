package p100ea;

import android.os.Bundle;
import androidx.recyclerview.widget.m;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import kotlin.jvm.internal.l;
import p121fa.a;
import p121fa.d;
import p121fa.e;
import p121fa.f;
import p121fa.g;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends m.e<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f57199a = new c();

    @Override // androidx.recyclerview.widget.m.e
    public final boolean a(a aVar, a aVar2) {
        a oldItem = aVar;
        a newItem = aVar2;
        l.g(oldItem, "oldItem");
        l.g(newItem, "newItem");
        if ((oldItem instanceof e) && (newItem instanceof e)) {
            y yVar = ((e) oldItem).f58065b.f86992d;
            CharSequence charSequence = yVar.f87169a;
            y yVar2 = ((e) newItem).f58065b.f86992d;
            if (l.c(charSequence, yVar2.f87169a) && l.c(yVar.f87170b, yVar2.f87170b)) {
                return l.c(yVar.f87181n, yVar2.f87181n);
            }
            return false;
        }
        if ((oldItem instanceof d) && (newItem instanceof d)) {
            CollectionItemView collectionItemView = ((d) oldItem).f58064b;
            String title = collectionItemView.getTitle();
            CollectionItemView collectionItemView2 = ((d) newItem).f58064b;
            return l.c(title, collectionItemView2.getTitle()) && l.c(collectionItemView.getSubTitle(), collectionItemView2.getSubTitle()) && l.c(collectionItemView.getImageUrl(), collectionItemView2.getImageUrl());
        }
        boolean z10 = oldItem instanceof p121fa.c;
        int i10 = oldItem.f58061a;
        int i11 = newItem.f58061a;
        if (z10 && (newItem instanceof p121fa.c)) {
            return i10 == i11;
        }
        if ((oldItem instanceof g) && (newItem instanceof g)) {
            return l.c(((g) oldItem).f58067b.getValue(), ((g) newItem).f58067b.getValue());
        }
        if ((oldItem instanceof f) && (newItem instanceof f)) {
            return l.c(((f) oldItem).f58066b.getValue(), ((f) newItem).f58066b.getValue());
        }
        return i10 == i11;
    }

    @Override // androidx.recyclerview.widget.m.e
    public final boolean b(a aVar, a aVar2) {
        a oldItem = aVar;
        a newItem = aVar2;
        l.g(oldItem, "oldItem");
        l.g(newItem, "newItem");
        if ((oldItem instanceof e) && (newItem instanceof e)) {
            Bundle bundle = ((e) oldItem).f58065b.f86992d.f87167J;
            Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)) : null;
            Bundle bundle2 = ((e) newItem).f58065b.f86992d.f87167J;
            return l.c(lValueOf, bundle2 != null ? Long.valueOf(bundle2.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)) : null);
        }
        if ((oldItem instanceof d) && (newItem instanceof d)) {
            return l.c(((d) oldItem).f58064b.getId(), ((d) newItem).f58064b.getId());
        }
        if ((oldItem instanceof p121fa.c) && (newItem instanceof p121fa.c)) {
            return ((p121fa.c) oldItem).f58063b == ((p121fa.c) newItem).f58063b;
        }
        return oldItem.f58061a == newItem.f58061a;
    }
}
