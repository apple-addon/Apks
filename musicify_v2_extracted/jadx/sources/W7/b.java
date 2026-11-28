package W7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.g;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.playback.BR;
import p338q8.U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24792a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0260b f24793b = new C0260b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f24794c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f24795d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f24796e = new e();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseCollectionItemView {
        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.connection_loss_description);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getString(R.string.network_error_btn_text);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.connection_loss_title);
        }
    }

    /* JADX INFO: renamed from: W7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0260b extends BaseCollectionItemView {
        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.connection_loss_search_description);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getString(R.string.network_error_btn_text);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.connection_loss_title);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends BaseCollectionItemView {
        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.celullar_data_turned_off_warning_message);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getString(R.string.network_error_btn_text);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.celullar_data_turned_off_warning_title);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends BaseCollectionItemView {
        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.network_error_description);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getString(R.string.network_error_btn_text);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.network_error_title);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends BaseCollectionItemView {
        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.network_error_search_description);
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getString(R.string.network_error_btn_text);
        }
    }

    public static ViewGroup a(Context context, BaseCollectionItemView baseCollectionItemView, boolean z10, String str, View.OnClickListener onClickListener) {
        U3 u9 = (U3) g.d(LayoutInflater.from(context), R.layout.error_page, null, false, g.f30585b);
        u9.j0(92, baseCollectionItemView);
        u9.j0(BR.showButton, Boolean.valueOf(z10));
        u9.j0(388, Boolean.FALSE);
        u9.f71222X.setOnClickListener(onClickListener);
        ViewGroup viewGroup = (ViewGroup) u9.f30564d;
        viewGroup.setTag(str);
        viewGroup.setOnTouchListener(new W7.a());
        return viewGroup;
    }
}
