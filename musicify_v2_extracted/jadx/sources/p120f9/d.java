package p120f9;

import android.content.Context;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p141g9.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f58041b0;

    public d() {
        throw null;
    }

    public d(Context context, l lVar, boolean z10, boolean z11, String str, int i10) {
        l lVar2;
        super(context, lVar, str, i10);
        int i11 = 0;
        boolean z12 = lVar != null && lVar.getItemCount() > 0;
        if (z10 && z12) {
            i11 = 1;
        }
        this.f58018W = i11;
        if (z11 && (lVar2 = this.f58023c) != null && lVar2.n() != null) {
            v();
        }
        this.f58041b0 = z11;
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        HashMap<Integer, CollectionItemView> map;
        if (this.f58018W == 1 && i10 == 0) {
            return new a(this.f58031x, this.l, this.f58029j);
        }
        if (this.f58025e == null && (map = this.f58017V) != null && map.containsKey(Integer.valueOf(i10))) {
            return this.f58017V.get(Integer.valueOf(i10));
        }
        int iBinarySearch = Collections.binarySearch(this.f58016U, Integer.valueOf(i10));
        if (iBinarySearch < 0) {
            iBinarySearch = Math.abs(iBinarySearch) - 1;
        }
        CollectionItemView itemAtIndex = super.getItemAtIndex((i10 - iBinarySearch) - this.f58018W);
        if (itemAtIndex == null) {
            return null;
        }
        if (r(itemAtIndex)) {
            itemAtIndex.setPlaying(this.f58013M);
        } else {
            itemAtIndex.setPlaying(false);
        }
        this.f58021Z.put(Long.valueOf(itemAtIndex.getPersistentId()), Integer.valueOf(i10));
        this.f58022a0.put(itemAtIndex.getId(), Integer.valueOf(i10));
        return itemAtIndex;
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return super.getItemCount() + this.f58015T + this.f58018W;
    }

    @Override // p120f9.b, com.apple.android.music.common.w0
    public final void release() {
        super.release();
        this.f58015T = 0;
    }

    @Override // p120f9.b
    public final boolean t(int i10) {
        return (i10 == 0 && this.f58018W == 1) || this.f58016U.contains(Integer.valueOf(i10));
    }

    public final void v() {
        l lVar;
        if (!this.f58041b0 || (lVar = this.f58023c) == null || lVar.n() == null) {
            return;
        }
        this.f58016U = n(this.f58023c.n());
        this.f58015T = this.f58023c.n().size();
    }

    public d(Context context, List<MediaEntity> list, boolean z10, boolean z11, String str, int i10) {
        l lVar;
        super(i10, context, str, list);
        int i11 = 0;
        boolean z12 = (list == null || list.isEmpty()) ? false : true;
        if (z10 && z12) {
            i11 = 1;
        }
        this.f58018W = i11;
        if (z11 && (lVar = this.f58023c) != null && lVar.n() != null) {
            v();
        }
        this.f58041b0 = z11;
    }
}
