package p620ea;

import android.os.Bundle;
import androidx.recyclerview.widget.C9444m;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import kotlin.jvm.internal.C19981l;
import p639fa.C18431a;
import p639fa.C18433c;
import p639fa.C18434d;
import p639fa.C18435e;
import p639fa.C18436f;
import p639fa.C18437g;
import p987z3.C25746y;

/* JADX INFO: renamed from: ea.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18263c extends C9444m.e<C18431a> {

    /* JADX INFO: renamed from: a */
    public static final C18263c f58715a = new C18263c();

    @Override // androidx.recyclerview.widget.C9444m.e
    /* JADX INFO: renamed from: a */
    public final boolean mo13735a(C18431a c18431a, C18431a c18431a2) {
        C18431a oldItem = c18431a;
        C18431a newItem = c18431a2;
        C19981l.m26525g(oldItem, "oldItem");
        C19981l.m26525g(newItem, "newItem");
        if ((oldItem instanceof C18435e) && (newItem instanceof C18435e)) {
            C25746y c25746y = ((C18435e) oldItem).f59610b.f88928d;
            CharSequence charSequence = c25746y.f89110a;
            C25746y c25746y2 = ((C18435e) newItem).f59610b.f88928d;
            if (C19981l.m26521c(charSequence, c25746y2.f89110a) && C19981l.m26521c(c25746y.f89111b, c25746y2.f89111b)) {
                return C19981l.m26521c(c25746y.f89123n, c25746y2.f89123n);
            }
            return false;
        }
        if ((oldItem instanceof C18434d) && (newItem instanceof C18434d)) {
            CollectionItemView collectionItemView = ((C18434d) oldItem).f59609b;
            String title = collectionItemView.getTitle();
            CollectionItemView collectionItemView2 = ((C18434d) newItem).f59609b;
            return C19981l.m26521c(title, collectionItemView2.getTitle()) && C19981l.m26521c(collectionItemView.getSubTitle(), collectionItemView2.getSubTitle()) && C19981l.m26521c(collectionItemView.getImageUrl(), collectionItemView2.getImageUrl());
        }
        boolean z10 = oldItem instanceof C18433c;
        int i10 = oldItem.f59606a;
        int i11 = newItem.f59606a;
        if (z10 && (newItem instanceof C18433c)) {
            return i10 == i11;
        }
        if ((oldItem instanceof C18437g) && (newItem instanceof C18437g)) {
            return C19981l.m26521c(((C18437g) oldItem).f59612b.getValue(), ((C18437g) newItem).f59612b.getValue());
        }
        if ((oldItem instanceof C18436f) && (newItem instanceof C18436f)) {
            return C19981l.m26521c(((C18436f) oldItem).f59611b.getValue(), ((C18436f) newItem).f59611b.getValue());
        }
        return i10 == i11;
    }

    @Override // androidx.recyclerview.widget.C9444m.e
    /* JADX INFO: renamed from: b */
    public final boolean mo13736b(C18431a c18431a, C18431a c18431a2) {
        C18431a oldItem = c18431a;
        C18431a newItem = c18431a2;
        C19981l.m26525g(oldItem, "oldItem");
        C19981l.m26525g(newItem, "newItem");
        if ((oldItem instanceof C18435e) && (newItem instanceof C18435e)) {
            Bundle bundle = ((C18435e) oldItem).f59610b.f88928d.f89108J;
            Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)) : null;
            Bundle bundle2 = ((C18435e) newItem).f59610b.f88928d.f89108J;
            return C19981l.m26521c(lValueOf, bundle2 != null ? Long.valueOf(bundle2.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)) : null);
        }
        if ((oldItem instanceof C18434d) && (newItem instanceof C18434d)) {
            return C19981l.m26521c(((C18434d) oldItem).f59609b.getId(), ((C18434d) newItem).f59609b.getId());
        }
        if ((oldItem instanceof C18433c) && (newItem instanceof C18433c)) {
            return ((C18433c) oldItem).f59608b == ((C18433c) newItem).f59608b;
        }
        return oldItem.f59606a == newItem.f59606a;
    }
}
