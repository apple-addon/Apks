package p829q8;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.util.ArrayList;
import java.util.List;
import p426U7.C6667a;

/* JADX INFO: renamed from: q8.D8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C21929D8 extends C6667a {

    /* JADX INFO: renamed from: c */
    public static int f71481c;

    /* JADX INFO: renamed from: b */
    public final int f71482b;

    public C21929D8(PageModule pageModule) {
        this.f22503a = pageModule;
        this.f71482b = f71481c;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int integer = AppleMusicApplication.C10541a.m15193a().getResources().getInteger(R.integer.limited_datasource_itemcount);
        f71481c = integer;
        this.f71482b = integer;
        if (!pageModule.isGroupedCollectionItemDataSource()) {
            if (pageModule.getKind() == 410) {
                this.f71482b = 999;
                return;
            }
            return;
        }
        List<CollectionItemView> groupedCollectionItemAtIndex = pageModule.getGroupedCollectionItemAtIndex(0);
        int countPerGroup = pageModule.getCountPerGroup();
        if (groupedCollectionItemAtIndex.size() != countPerGroup) {
            this.f71482b = 1;
            return;
        }
        int i10 = f71481c;
        int i11 = i10 / countPerGroup;
        this.f71482b = i11;
        if (i10 % countPerGroup > 0) {
            i11++;
            this.f71482b = i11;
        }
        this.f71482b = i11;
        this.f71482b = Math.min(i11, pageModule.getItemCount());
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return this.f22503a.getGroupedCollectionItemAtIndex(Math.min(i10, this.f71482b - 1));
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        PageModule pageModule = this.f22503a;
        int iMin = Math.min(pageModule.getItemCount(), this.f71482b);
        return (i10 <= iMin + (-1) || pageModule.getStaticContentItems() == null) ? pageModule.getItemAtIndex(Math.min(i10, this.f71482b - 1)) : (CollectionItemView) new ArrayList(pageModule.getStaticContentItems().values()).get(i10 - iMin);
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        PageModule pageModule = this.f22503a;
        if (pageModule.getStaticContentItems() == null || pageModule.getStaticContentItems().size() <= 0) {
            return Math.min(pageModule.getItemCount(), this.f71482b);
        }
        return pageModule.getStaticContentItems().size() + Math.min(pageModule.getItemCount(), this.f71482b);
    }
}
