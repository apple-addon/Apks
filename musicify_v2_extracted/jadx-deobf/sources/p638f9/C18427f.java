package p638f9;

import android.content.Context;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import p524Z6.InterfaceC8239f;
import p657g9.C18693a;

/* JADX INFO: renamed from: f9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C18427f extends C18423b {

    /* JADX INFO: renamed from: b0 */
    public final boolean f59587b0;

    /* JADX INFO: renamed from: c0 */
    public long f59588c0;

    /* JADX INFO: renamed from: d0 */
    public String f59589d0;

    /* JADX INFO: renamed from: e0 */
    public String f59590e0;

    /* JADX INFO: renamed from: f0 */
    public C18426e f59591f0;

    /* JADX INFO: renamed from: g0 */
    public C18693a f59592g0;

    /* JADX INFO: renamed from: h0 */
    public final String f59593h0;

    public C18427f(Context context, AbstractC10525l abstractC10525l, boolean z10, boolean z11, boolean z12, String str, int i10) {
        AbstractC10525l abstractC10525l2;
        super(context, abstractC10525l, str, i10);
        this.f59571h = context;
        int i11 = 0;
        boolean z13 = abstractC10525l != null && abstractC10525l.getItemCount() > 0;
        if (z10 && z13) {
            i11 = 1;
        }
        this.f59561W = i11;
        this.f59587b0 = z11;
        this.f59593h0 = str;
        if (!z12 || (abstractC10525l2 = this.f59566c) == null || abstractC10525l2.mo15153n() == null) {
            return;
        }
        this.f59559U = m24577n(this.f59566c.mo15153n());
        this.f59558T = this.f59566c.mo15153n().size();
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public CollectionItemView getItemAtIndex(int i10) {
        String string;
        AbstractC10525l abstractC10525l = this.f59566c;
        if (abstractC10525l == null && this.f59568e == null) {
            return null;
        }
        int i11 = (abstractC10525l == null || !abstractC10525l.m15162h()) ? this.f59572j : 0;
        if (i10 == 0 && this.f59561W == 1) {
            if (this.f59592g0 == null) {
                this.f59592g0 = new C18693a(this.f59575x, this.f59574l, this.f59572j);
            }
            return this.f59592g0;
        }
        int i12 = this.f59561W;
        int i13 = i11 + i12;
        if (i10 < i13) {
            return super.getItemAtIndex(i10 - i12);
        }
        if (i10 != i13) {
            return null;
        }
        if (this.f59591f0 == null) {
            if (this.f59574l != 27) {
                Context context = this.f59571h;
                String str = this.f59590e0;
                if (str == null) {
                    str = this.f59593h0;
                }
                string = context.getString(R.string.see_more_by, str);
            } else {
                string = this.f59571h.getString(R.string.show_all_episodes);
            }
            this.f59591f0 = new C18426e(this, string);
        }
        return this.f59591f0;
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        int i10;
        String str;
        AbstractC10525l abstractC10525l = this.f59566c;
        int i11 = 0;
        if (((abstractC10525l == null || abstractC10525l.m15162h()) && this.f59568e == null) || (i10 = this.f59572j) <= 0) {
            return 0;
        }
        int i12 = i10 + this.f59561W;
        if (!this.f59587b0 && (str = this.f59589d0) != null && !str.isEmpty() && !"0".equals(this.f59589d0)) {
            i11 = 1;
        }
        return i11 + i12;
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // p638f9.C18423b
    /* JADX INFO: renamed from: t */
    public boolean mo24581t(int i10) {
        String str;
        return (this.f59561W == 1 && i10 == 0) || !(this.f59587b0 || (str = this.f59589d0) == null || str.isEmpty() || "0".equals(this.f59589d0) || i10 != getItemCount() - 1);
    }

    public C18427f(Context context, List<MediaEntity> list, boolean z10, boolean z11, boolean z12, String str, int i10) {
        AbstractC10525l abstractC10525l;
        super(i10, context, str, list);
        this.f59571h = context;
        int i11 = 0;
        boolean z13 = (list == null || list.isEmpty()) ? false : true;
        if (z10 && z13) {
            i11 = 1;
        }
        this.f59561W = i11;
        this.f59587b0 = z11;
        this.f59593h0 = str;
        if (!z12 || (abstractC10525l = this.f59566c) == null || abstractC10525l.mo15153n() == null) {
            return;
        }
        this.f59559U = m24577n(this.f59566c.mo15153n());
        this.f59558T = this.f59566c.mo15153n().size();
    }

    @Override // p638f9.C18423b, com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
    }
}
