package p338q8;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentTypeAware;
import com.apple.android.music.model.PageModule;
import p199j7.a;

/* JADX INFO: renamed from: q8.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6171w0 extends f {
    void a(int i10, View view, CollectionItemView collectionItemView);

    int b(ContentTypeAware contentTypeAware);

    void c(CustomTextView customTextView, CollectionItemView collectionItemView);

    void d(TextView textView, CollectionItemView collectionItemView, boolean z10);

    void e(InterfaceC6171w0 interfaceC6171w0, TextView textView, CollectionItemView collectionItemView);

    R0 f(Context context, Z6.f fVar);

    int g();

    void h(View view, CollectionItemView collectionItemView);

    void i(TextView textView, CollectionItemView collectionItemView, boolean z10);

    void j(CustomTextView customTextView, int i10);

    a k(CollectionItemView collectionItemView);

    void l(CustomTextView customTextView, CollectionItemView collectionItemView);

    void m(TextView textView, CollectionItemView collectionItemView);

    boolean n(Z6.f fVar);

    String q(TextView textView, CollectionItemView collectionItemView, boolean z10);

    void r(View view, CollectionItemView collectionItemView);

    void s(TextView textView, CollectionItemView collectionItemView);

    int t(int i10);

    void u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10);

    void v(CustomImageView customImageView, float f10, CollectionItemView collectionItemView);

    boolean w(PageModule pageModule);

    void x(View view);

    void y(ImageView imageView, CollectionItemView collectionItemView);
}
