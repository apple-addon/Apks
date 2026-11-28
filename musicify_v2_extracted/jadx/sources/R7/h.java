package R7;

import com.apple.android.music.common.w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends w0 implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16956c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16957a;

        public a(String str) {
            this.f16957a = str;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getSubTitle() {
            return null;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            String str = this.f16957a;
            return str == null ? "" : str;
        }
    }

    public h(String str) {
        this.f16956c = new a(str);
    }

    @Override // R7.f
    public final String b() {
        return "";
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        return 1112;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f16956c;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return 1;
    }

    @Override // R7.f
    public final int getViewCount() {
        return 0;
    }

    @Override // R7.f
    public final String j() {
        return "";
    }
}
