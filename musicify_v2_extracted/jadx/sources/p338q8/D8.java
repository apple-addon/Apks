package p338q8;

import U7.a;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class D8 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f69773c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f69774b;

    public D8(PageModule pageModule) {
        this.f22217a = pageModule;
        this.f69774b = f69773c;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int integer = AppleMusicApplication.a.a().getResources().getInteger(R.integer.limited_datasource_itemcount);
        f69773c = integer;
        this.f69774b = integer;
        if (!pageModule.isGroupedCollectionItemDataSource()) {
            if (pageModule.getKind() == 410) {
                this.f69774b = 999;
                return;
            }
            return;
        }
        List<CollectionItemView> groupedCollectionItemAtIndex = pageModule.getGroupedCollectionItemAtIndex(0);
        int countPerGroup = pageModule.getCountPerGroup();
        if (groupedCollectionItemAtIndex.size() != countPerGroup) {
            this.f69774b = 1;
            return;
        }
        int i10 = f69773c;
        int i11 = i10 / countPerGroup;
        this.f69774b = i11;
        if (i10 % countPerGroup > 0) {
            i11++;
            this.f69774b = i11;
        }
        this.f69774b = i11;
        this.f69774b = Math.min(i11, pageModule.getItemCount());
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return this.f22217a.getGroupedCollectionItemAtIndex(Math.min(i10, this.f69774b - 1));
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        PageModule pageModule = this.f22217a;
        int iMin = Math.min(pageModule.getItemCount(), this.f69774b);
        return (i10 <= iMin + (-1) || pageModule.getStaticContentItems() == null) ? pageModule.getItemAtIndex(Math.min(i10, this.f69774b - 1)) : (CollectionItemView) new ArrayList(pageModule.getStaticContentItems().values()).get(i10 - iMin);
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final int getItemCount() {
        PageModule pageModule = this.f22217a;
        if (pageModule.getStaticContentItems() == null || pageModule.getStaticContentItems().size() <= 0) {
            return Math.min(pageModule.getItemCount(), this.f69774b);
        }
        return pageModule.getStaticContentItems().size() + Math.min(pageModule.getItemCount(), this.f69774b);
    }
}
