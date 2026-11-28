package p621eb;

import ad.C8488h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import bd.AbstractC9948g;
import com.apple.android.music.R;
import com.apple.android.music.common.views.C12081H;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.utils.C15564i;
import java.util.ArrayList;
import java.util.Collection;
import p369Rc.AbstractC5098m;
import p369Rc.C5096k;
import p689i7.C19116a;
import p689i7.C19120e;

/* JADX INFO: renamed from: eb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18265a extends C12081H {

    /* JADX INFO: renamed from: n */
    public static final C8488h f58716n = (C8488h) new C8488h().m10978F(AbstractC5098m.f17337b, new C5096k());

    /* JADX INFO: renamed from: b */
    public Paint f58717b;

    /* JADX INFO: renamed from: c */
    public Paint f58718c;

    /* JADX INFO: renamed from: d */
    public int f58719d;

    /* JADX INFO: renamed from: e */
    public int f58720e;

    /* JADX INFO: renamed from: f */
    public int f58721f;

    /* JADX INFO: renamed from: g */
    public ArrayList f58722g;

    /* JADX INFO: renamed from: h */
    public Context f58723h;

    /* JADX INFO: renamed from: i */
    public CollectionItemView f58724i;

    /* JADX INFO: renamed from: j */
    public View f58725j;

    /* JADX INFO: renamed from: k */
    public TextView f58726k;

    /* JADX INFO: renamed from: l */
    public int f58727l;

    /* JADX INFO: renamed from: m */
    public int f58728m;

    /* JADX INFO: renamed from: eb.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC9948g<Bitmap> {

        /* JADX INFO: renamed from: b */
        public Bitmap f58729b;

        /* JADX INFO: renamed from: c */
        public String f58730c;

        public a() {
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // bd.InterfaceC9950i
        /* JADX INFO: renamed from: d */
        public final void mo9651d(Object obj) {
            this.f58729b = (Bitmap) obj;
            C8488h c8488h = C18265a.f58716n;
            C18265a c18265a = C18265a.this;
            ?? r10 = c18265a.f43539a;
            int i10 = c18265a.f58728m;
            r10.invalidate(0, (i10 - c18265a.f58720e) + c18265a.f58719d, c18265a.f58727l, i10);
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // bd.AbstractC9942a, bd.InterfaceC9950i
        /* JADX INFO: renamed from: i */
        public final void mo11001i(Drawable drawable) {
            Bitmap bitmap = this.f58729b;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f58729b.recycle();
            }
            this.f58729b = null;
            C8488h c8488h = C18265a.f58716n;
            C18265a c18265a = C18265a.this;
            ?? r10 = c18265a.f43539a;
            int i10 = c18265a.f58728m;
            r10.invalidate(0, (i10 - c18265a.f58720e) + c18265a.f58719d, c18265a.f58727l, i10);
        }
    }

    @Override // com.apple.android.music.common.views.C12081H, com.apple.android.music.common.views.InterfaceC12132f0
    /* JADX INFO: renamed from: a */
    public final void mo16150a(Canvas canvas) {
        ArrayList arrayList;
        String str;
        if (this.f58727l == 0 || this.f58728m == 0 || (arrayList = this.f58722g) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < this.f58722g.size(); i10++) {
            a aVar = (a) this.f58722g.get(i10);
            int i11 = this.f58721f * i10;
            int i12 = this.f58727l;
            int i13 = this.f58720e;
            int i14 = this.f58719d;
            int i15 = ((i12 - i13) - i14) - i11;
            int i16 = (this.f58728m - i13) - i14;
            if (aVar.f58729b == null && (str = aVar.f58730c) != null && !str.isEmpty()) {
                int i17 = this.f58719d * 2;
                if (this.f58725j == null) {
                    FrameLayout frameLayout = new FrameLayout(this.f58723h);
                    int i18 = this.f58719d * 2;
                    frameLayout.setLayoutParams(new ViewGroup.LayoutParams(i18, i18));
                    View viewInflate = LayoutInflater.from(this.f58723h).inflate(R.layout.view_badge_monogram, (ViewGroup) frameLayout, true);
                    this.f58725j = viewInflate;
                    this.f58726k = (TextView) viewInflate.findViewById(R.id.monogram_text);
                }
                String str2 = aVar.f58730c;
                int i19 = Monogram.f43588f;
                String strM19423f = C15564i.m19423f(str2);
                this.f58726k.setText(strM19423f.substring(0, Math.min(strM19423f.length(), 2)));
                this.f58725j.measure(View.MeasureSpec.makeMeasureSpec(i17, 0), View.MeasureSpec.makeMeasureSpec(i17, 0));
                this.f58725j.layout(0, 0, i17, i17);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i17, i17, Bitmap.Config.ARGB_8888);
                this.f58725j.draw(new Canvas(bitmapCreateBitmap));
                Bitmap bitmap = aVar.f58729b;
                if (bitmap != null && !bitmap.isRecycled()) {
                    aVar.f58729b.recycle();
                }
                aVar.f58729b = bitmapCreateBitmap;
            }
            Bitmap bitmap2 = aVar.f58729b;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                int i20 = this.f58727l;
                int i21 = this.f58720e;
                canvas.drawCircle((i20 - i21) - i11, this.f58728m - i21, this.f58719d, this.f58717b);
                canvas.drawBitmap(aVar.f58729b, i15, i16, (Paint) null);
                int i22 = this.f58727l;
                int i23 = this.f58720e;
                canvas.drawCircle((i22 - i23) - i11, this.f58728m - i23, this.f58719d, this.f58718c);
            }
        }
    }

    @Override // com.apple.android.music.common.views.C12081H, com.apple.android.music.common.views.InterfaceC12132f0
    /* JADX INFO: renamed from: c */
    public final boolean mo16152c() {
        return true;
    }

    @Override // com.apple.android.music.common.views.C12081H, com.apple.android.music.common.views.InterfaceC12132f0
    /* JADX INFO: renamed from: d */
    public final void mo16153d(int i10, int i11) {
        if (this.f58727l == i10 && this.f58728m == i11) {
            return;
        }
        this.f58727l = i10;
        this.f58728m = i11;
        m24267f(this.f58724i);
    }

    /* JADX INFO: renamed from: e */
    public final void m24266e(int i10, int i11, Context context, CollectionItemView collectionItemView) {
        this.f58723h = context;
        this.f58727l = i10;
        this.f58728m = i11;
        if (this.f58717b == null) {
            Paint paint = new Paint();
            this.f58717b = paint;
            paint.setColor(context.getResources().getColor(R.color.monogram_gradient_end));
            this.f58717b.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint();
            this.f58718c = paint2;
            paint2.setStrokeWidth(2.0f);
            this.f58718c.setColor(-1);
            this.f58718c.setStyle(Paint.Style.STROKE);
            this.f58718c.setAntiAlias(true);
            this.f58719d = context.getResources().getDimensionPixelSize(R.dimen.social_badge_size);
            this.f58721f = context.getResources().getDimensionPixelSize(R.dimen.social_badge_big_space);
            this.f58720e = context.getResources().getDimensionPixelSize(R.dimen.smaller_margin_8) + this.f58719d;
        }
        m24267f(collectionItemView);
    }

    /* JADX INFO: renamed from: f */
    public final void m24267f(CollectionItemView collectionItemView) {
        Collection<CollectionItemView> socialProfiles;
        this.f58724i = collectionItemView;
        this.f58722g = null;
        if (collectionItemView == null || (socialProfiles = collectionItemView.getSocialProfiles()) == null) {
            return;
        }
        this.f58722g = new ArrayList();
        for (CollectionItemView collectionItemView2 : socialProfiles) {
            if (collectionItemView2 != null && (collectionItemView2 instanceof SocialProfile)) {
                SocialProfile socialProfile = (SocialProfile) collectionItemView2;
                a aVar = new a();
                String title = socialProfile.getTitle();
                if (title == null || title.isEmpty()) {
                    title = socialProfile.getSubTitle();
                }
                aVar.f58730c = title;
                this.f58722g.add(aVar);
                int i10 = this.f58719d * 2;
                boolean zM25331i = C19116a.m25331i(collectionItemView2.getPersistentId());
                C8488h c8488h = f58716n;
                if (zM25331i) {
                    C19120e.c cVar = new C19120e.c(C19116a.m25328f(collectionItemView2.getPersistentId()), i10, i10, aVar);
                    cVar.f61271d = c8488h;
                    C19120e.m25345f(cVar);
                } else if (collectionItemView2.getImageUrl() != null) {
                    C19120e.c cVar2 = new C19120e.c(collectionItemView2.getImageUrl(), i10, i10, aVar);
                    cVar2.f61271d = c8488h;
                    C19120e.m25345f(cVar2);
                }
            }
        }
    }
}
