package p638f9;

import android.content.Context;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p657g9.C18693a;

/* JADX INFO: renamed from: f9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18425d extends C18423b {

    /* JADX INFO: renamed from: b0 */
    public final boolean f59585b0;

    public C18425d() {
        throw null;
    }

    public C18425d(Context context, AbstractC10525l abstractC10525l, boolean z10, boolean z11, String str, int i10) {
        AbstractC10525l abstractC10525l2;
        super(context, abstractC10525l, str, i10);
        int i11 = 0;
        boolean z12 = abstractC10525l != null && abstractC10525l.getItemCount() > 0;
        if (z10 && z12) {
            i11 = 1;
        }
        this.f59561W = i11;
        if (z11 && (abstractC10525l2 = this.f59566c) != null && abstractC10525l2.mo15153n() != null) {
            m24585v();
        }
        this.f59585b0 = z11;
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        HashMap<Integer, CollectionItemView> map;
        if (this.f59561W == 1 && i10 == 0) {
            return new C18693a(this.f59575x, this.f59574l, this.f59572j);
        }
        if (this.f59568e == null && (map = this.f59560V) != null && map.containsKey(Integer.valueOf(i10))) {
            return this.f59560V.get(Integer.valueOf(i10));
        }
        int iBinarySearch = Collections.binarySearch(this.f59559U, Integer.valueOf(i10));
        if (iBinarySearch < 0) {
            iBinarySearch = Math.abs(iBinarySearch) - 1;
        }
        CollectionItemView itemAtIndex = super.getItemAtIndex((i10 - iBinarySearch) - this.f59561W);
        if (itemAtIndex == null) {
            return null;
        }
        if (m24580r(itemAtIndex)) {
            itemAtIndex.setPlaying(this.f59556M);
        } else {
            itemAtIndex.setPlaying(false);
        }
        this.f59564Z.put(Long.valueOf(itemAtIndex.getPersistentId()), Integer.valueOf(i10));
        this.f59565a0.put(itemAtIndex.getId(), Integer.valueOf(i10));
        return itemAtIndex;
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return super.getItemCount() + this.f59558T + this.f59561W;
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0
    public final void release() {
        super.release();
        this.f59558T = 0;
    }

    @Override // p638f9.C18423b
    /* JADX INFO: renamed from: t */
    public final boolean mo24581t(int i10) {
        return (i10 == 0 && this.f59561W == 1) || this.f59559U.contains(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: v */
    public final void m24585v() {
        AbstractC10525l abstractC10525l;
        if (!this.f59585b0 || (abstractC10525l = this.f59566c) == null || abstractC10525l.mo15153n() == null) {
            return;
        }
        this.f59559U = m24577n(this.f59566c.mo15153n());
        this.f59558T = this.f59566c.mo15153n().size();
    }

    public C18425d(Context context, List<MediaEntity> list, boolean z10, boolean z11, String str, int i10) {
        AbstractC10525l abstractC10525l;
        super(i10, context, str, list);
        int i11 = 0;
        boolean z12 = (list == null || list.isEmpty()) ? false : true;
        if (z10 && z12) {
            i11 = 1;
        }
        this.f59561W = i11;
        if (z11 && (abstractC10525l = this.f59566c) != null && abstractC10525l.mo15153n() != null) {
            m24585v();
        }
        this.f59585b0 = z11;
    }
}
