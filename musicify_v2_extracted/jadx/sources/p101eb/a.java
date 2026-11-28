package p101eb;

import Rc.k;
import Rc.m;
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
import com.apple.android.music.R;
import com.apple.android.music.common.views.H;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.utils.C4153i;
import java.util.ArrayList;
import java.util.Collection;
import p015ad.h;
import p037bd.g;
import p179i7.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends H {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h f57200n = (h) new h().F(m.f17119b, new k());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f57201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f57202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f57206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f57207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CollectionItemView f57208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f57209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f57210k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f57211m;

    /* JADX INFO: renamed from: eb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0673a extends g<Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Bitmap f57212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f57213c;

        public C0673a() {
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // p037bd.i
        public final void d(Object obj) {
            this.f57212b = (Bitmap) obj;
            h hVar = a.f57200n;
            a aVar = a.this;
            ?? r10 = aVar.f42341a;
            int i10 = aVar.f57211m;
            r10.invalidate(0, (i10 - aVar.f57204e) + aVar.f57203d, aVar.l, i10);
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // p037bd.a, p037bd.i
        public final void i(Drawable drawable) {
            Bitmap bitmap = this.f57212b;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f57212b.recycle();
            }
            this.f57212b = null;
            h hVar = a.f57200n;
            a aVar = a.this;
            ?? r10 = aVar.f42341a;
            int i10 = aVar.f57211m;
            r10.invalidate(0, (i10 - aVar.f57204e) + aVar.f57203d, aVar.l, i10);
        }
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void a(Canvas canvas) {
        ArrayList arrayList;
        String str;
        if (this.l == 0 || this.f57211m == 0 || (arrayList = this.f57206g) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < this.f57206g.size(); i10++) {
            C0673a c0673a = (C0673a) this.f57206g.get(i10);
            int i11 = this.f57205f * i10;
            int i12 = this.l;
            int i13 = this.f57204e;
            int i14 = this.f57203d;
            int i15 = ((i12 - i13) - i14) - i11;
            int i16 = (this.f57211m - i13) - i14;
            if (c0673a.f57212b == null && (str = c0673a.f57213c) != null && !str.isEmpty()) {
                int i17 = this.f57203d * 2;
                if (this.f57209j == null) {
                    FrameLayout frameLayout = new FrameLayout(this.f57207h);
                    int i18 = this.f57203d * 2;
                    frameLayout.setLayoutParams(new ViewGroup.LayoutParams(i18, i18));
                    View viewInflate = LayoutInflater.from(this.f57207h).inflate(R.layout.view_badge_monogram, (ViewGroup) frameLayout, true);
                    this.f57209j = viewInflate;
                    this.f57210k = (TextView) viewInflate.findViewById(R.id.monogram_text);
                }
                String str2 = c0673a.f57213c;
                int i19 = Monogram.f42389f;
                String strF = C4153i.f(str2);
                this.f57210k.setText(strF.substring(0, Math.min(strF.length(), 2)));
                this.f57209j.measure(View.MeasureSpec.makeMeasureSpec(i17, 0), View.MeasureSpec.makeMeasureSpec(i17, 0));
                this.f57209j.layout(0, 0, i17, i17);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i17, i17, Bitmap.Config.ARGB_8888);
                this.f57209j.draw(new Canvas(bitmapCreateBitmap));
                Bitmap bitmap = c0673a.f57212b;
                if (bitmap != null && !bitmap.isRecycled()) {
                    c0673a.f57212b.recycle();
                }
                c0673a.f57212b = bitmapCreateBitmap;
            }
            Bitmap bitmap2 = c0673a.f57212b;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                int i20 = this.l;
                int i21 = this.f57204e;
                canvas.drawCircle((i20 - i21) - i11, this.f57211m - i21, this.f57203d, this.f57201b);
                canvas.drawBitmap(c0673a.f57212b, i15, i16, (Paint) null);
                int i22 = this.l;
                int i23 = this.f57204e;
                canvas.drawCircle((i22 - i23) - i11, this.f57211m - i23, this.f57203d, this.f57202c);
            }
        }
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final boolean c() {
        return true;
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void d(int i10, int i11) {
        if (this.l == i10 && this.f57211m == i11) {
            return;
        }
        this.l = i10;
        this.f57211m = i11;
        f(this.f57208i);
    }

    public final void e(int i10, int i11, Context context, CollectionItemView collectionItemView) {
        this.f57207h = context;
        this.l = i10;
        this.f57211m = i11;
        if (this.f57201b == null) {
            Paint paint = new Paint();
            this.f57201b = paint;
            paint.setColor(context.getResources().getColor(R.color.monogram_gradient_end));
            this.f57201b.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint();
            this.f57202c = paint2;
            paint2.setStrokeWidth(2.0f);
            this.f57202c.setColor(-1);
            this.f57202c.setStyle(Paint.Style.STROKE);
            this.f57202c.setAntiAlias(true);
            this.f57203d = context.getResources().getDimensionPixelSize(R.dimen.social_badge_size);
            this.f57205f = context.getResources().getDimensionPixelSize(R.dimen.social_badge_big_space);
            this.f57204e = context.getResources().getDimensionPixelSize(R.dimen.smaller_margin_8) + this.f57203d;
        }
        f(collectionItemView);
    }

    public final void f(CollectionItemView collectionItemView) {
        Collection<CollectionItemView> socialProfiles;
        this.f57208i = collectionItemView;
        this.f57206g = null;
        if (collectionItemView == null || (socialProfiles = collectionItemView.getSocialProfiles()) == null) {
            return;
        }
        this.f57206g = new ArrayList();
        for (CollectionItemView collectionItemView2 : socialProfiles) {
            if (collectionItemView2 != null && (collectionItemView2 instanceof SocialProfile)) {
                SocialProfile socialProfile = (SocialProfile) collectionItemView2;
                C0673a c0673a = new C0673a();
                String title = socialProfile.getTitle();
                if (title == null || title.isEmpty()) {
                    title = socialProfile.getSubTitle();
                }
                c0673a.f57213c = title;
                this.f57206g.add(c0673a);
                int i10 = this.f57203d * 2;
                boolean zI = p179i7.a.i(collectionItemView2.getPersistentId());
                h hVar = f57200n;
                if (zI) {
                    e.c cVar = new e.c(p179i7.a.f(collectionItemView2.getPersistentId()), i10, i10, c0673a);
                    cVar.f59703d = hVar;
                    e.f(cVar);
                } else if (collectionItemView2.getImageUrl() != null) {
                    e.c cVar2 = new e.c(collectionItemView2.getImageUrl(), i10, i10, c0673a);
                    cVar2.f59703d = hVar;
                    e.f(cVar2);
                }
            }
        }
    }
}
