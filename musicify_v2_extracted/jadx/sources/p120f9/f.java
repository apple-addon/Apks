package p120f9;

import android.content.Context;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import p141g9.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class f extends b {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f58043b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f58044c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f58045d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f58046e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public e f58047f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public a f58048g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final String f58049h0;

    public f(Context context, l lVar, boolean z10, boolean z11, boolean z12, String str, int i10) {
        l lVar2;
        super(context, lVar, str, i10);
        this.f58028h = context;
        int i11 = 0;
        boolean z13 = lVar != null && lVar.getItemCount() > 0;
        if (z10 && z13) {
            i11 = 1;
        }
        this.f58018W = i11;
        this.f58043b0 = z11;
        this.f58049h0 = str;
        if (!z12 || (lVar2 = this.f58023c) == null || lVar2.n() == null) {
            return;
        }
        this.f58016U = n(this.f58023c.n());
        this.f58015T = this.f58023c.n().size();
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public CollectionItemView getItemAtIndex(int i10) {
        String string;
        l lVar = this.f58023c;
        if (lVar == null && this.f58025e == null) {
            return null;
        }
        int i11 = (lVar == null || !lVar.h()) ? this.f58029j : 0;
        if (i10 == 0 && this.f58018W == 1) {
            if (this.f58048g0 == null) {
                this.f58048g0 = new a(this.f58031x, this.l, this.f58029j);
            }
            return this.f58048g0;
        }
        int i12 = this.f58018W;
        int i13 = i11 + i12;
        if (i10 < i13) {
            return super.getItemAtIndex(i10 - i12);
        }
        if (i10 != i13) {
            return null;
        }
        if (this.f58047f0 == null) {
            if (this.l != 27) {
                Context context = this.f58028h;
                String str = this.f58046e0;
                if (str == null) {
                    str = this.f58049h0;
                }
                string = context.getString(R.string.see_more_by, str);
            } else {
                string = this.f58028h.getString(R.string.show_all_episodes);
            }
            this.f58047f0 = new e(this, string);
        }
        return this.f58047f0;
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        int i10;
        String str;
        l lVar = this.f58023c;
        int i11 = 0;
        if (((lVar == null || lVar.h()) && this.f58025e == null) || (i10 = this.f58029j) <= 0) {
            return 0;
        }
        int i12 = i10 + this.f58018W;
        if (!this.f58043b0 && (str = this.f58045d0) != null && !str.isEmpty() && !"0".equals(this.f58045d0)) {
            i11 = 1;
        }
        return i11 + i12;
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // p120f9.b
    public boolean t(int i10) {
        String str;
        return (this.f58018W == 1 && i10 == 0) || !(this.f58043b0 || (str = this.f58045d0) == null || str.isEmpty() || "0".equals(this.f58045d0) || i10 != getItemCount() - 1);
    }

    public f(Context context, List<MediaEntity> list, boolean z10, boolean z11, boolean z12, String str, int i10) {
        l lVar;
        super(i10, context, str, list);
        this.f58028h = context;
        int i11 = 0;
        boolean z13 = (list == null || list.isEmpty()) ? false : true;
        if (z10 && z13) {
            i11 = 1;
        }
        this.f58018W = i11;
        this.f58043b0 = z11;
        this.f58049h0 = str;
        if (!z12 || (lVar = this.f58023c) == null || lVar.n() == null) {
            return;
        }
        this.f58016U = n(this.f58023c.n());
        this.f58015T = this.f58023c.n().size();
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(Z6.f.a aVar) {
    }
}
