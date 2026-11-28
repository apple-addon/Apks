package p364R7;

import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: R7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5041h extends C12174w0 implements InterfaceC5039f {

    /* JADX INFO: renamed from: c */
    public final a f17172c;

    /* JADX INFO: renamed from: R7.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f17173a;

        public a(String str) {
            this.f17173a = str;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getSubTitle() {
            return null;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            String str = this.f17173a;
            return str == null ? "" : str;
        }
    }

    public C5041h(String str) {
        this.f17172c = new a(str);
    }

    @Override // p364R7.InterfaceC5039f
    /* JADX INFO: renamed from: b */
    public final String mo7340b() {
        return "";
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        return 1112;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f17172c;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return 1;
    }

    @Override // p364R7.InterfaceC5039f
    public final int getViewCount() {
        return 0;
    }

    @Override // p364R7.InterfaceC5039f
    /* JADX INFO: renamed from: j */
    public final String mo7341j() {
        return "";
    }
}
