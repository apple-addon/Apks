package p910v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.HashMap;
import p943x2.C24861E;

/* JADX INFO: renamed from: v5.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23643B extends AbstractC23659p {

    /* JADX INFO: renamed from: f0 */
    public static final String[] f78990f0 = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: e0 */
    public int f78991e0 = 3;

    /* JADX INFO: renamed from: v5.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AnimatorListenerAdapter implements AbstractC23659p.d {

        /* JADX INFO: renamed from: a */
        public final View f78992a;

        /* JADX INFO: renamed from: b */
        public final int f78993b;

        /* JADX INFO: renamed from: c */
        public final ViewGroup f78994c;

        /* JADX INFO: renamed from: e */
        public boolean f78996e;

        /* JADX INFO: renamed from: f */
        public boolean f78997f = false;

        /* JADX INFO: renamed from: d */
        public final boolean f78995d = true;

        public a(View view, int i10) {
            this.f78992a = view;
            this.f78993b = i10;
            this.f78994c = (ViewGroup) view.getParent();
            m29993h(true);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: a */
        public final void mo29991a() {
            m29993h(false);
            if (this.f78997f) {
                return;
            }
            C23667x.a aVar = C23667x.f79149a;
            this.f78992a.setTransitionVisibility(this.f78993b);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: d */
        public final void mo29992d() {
            m29993h(true);
            if (this.f78997f) {
                return;
            }
            C23667x.a aVar = C23667x.f79149a;
            this.f78992a.setTransitionVisibility(0);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
            abstractC23659p.mo30032y(this);
        }

        /* JADX INFO: renamed from: h */
        public final void m29993h(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f78995d || this.f78996e == z10 || (viewGroup = this.f78994c) == null) {
                return;
            }
            this.f78996e = z10;
            viewGroup.suppressLayout(z10);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f78997f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f78997f) {
                C23667x.a aVar = C23667x.f79149a;
                this.f78992a.setTransitionVisibility(this.f78993b);
                ViewGroup viewGroup = this.f78994c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m29993h(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                C23667x.a aVar = C23667x.f79149a;
                this.f78992a.setTransitionVisibility(0);
                ViewGroup viewGroup = this.f78994c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            if (!this.f78997f) {
                C23667x.a aVar = C23667x.f79149a;
                this.f78992a.setTransitionVisibility(this.f78993b);
                ViewGroup viewGroup = this.f78994c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m29993h(false);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: c */
        public final void mo17451c(AbstractC23659p abstractC23659p) {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: f */
        public final void mo17324f(AbstractC23659p abstractC23659p) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: v5.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AnimatorListenerAdapter implements AbstractC23659p.d {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f78998a;

        /* JADX INFO: renamed from: b */
        public final View f78999b;

        /* JADX INFO: renamed from: c */
        public final View f79000c;

        /* JADX INFO: renamed from: d */
        public boolean f79001d = true;

        public b(ViewGroup viewGroup, View view, View view2) {
            this.f78998a = viewGroup;
            this.f78999b = view;
            this.f79000c = view2;
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: c */
        public final void mo17451c(AbstractC23659p abstractC23659p) {
            if (this.f79001d) {
                m29994h();
            }
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
            abstractC23659p.mo30032y(this);
        }

        /* JADX INFO: renamed from: h */
        public final void m29994h() {
            this.f79000c.setTag(R.id.save_overlay_view, null);
            this.f78998a.getOverlay().remove(this.f78999b);
            this.f79001d = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            m29994h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            this.f78998a.getOverlay().remove(this.f78999b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            View view = this.f78999b;
            if (view.getParent() == null) {
                C24861E.m30916a(this.f78998a, view);
            } else {
                AbstractC23643B.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                View view = this.f79000c;
                View view2 = this.f78999b;
                view.setTag(R.id.save_overlay_view, view2);
                C24861E.m30916a(this.f78998a, view2);
                this.f79001d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            m29994h();
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: a */
        public final void mo29991a() {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: d */
        public final void mo29992d() {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: f */
        public final void mo17324f(AbstractC23659p abstractC23659p) {
        }
    }

    /* JADX INFO: renamed from: v5.B$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public boolean f79003a;

        /* JADX INFO: renamed from: b */
        public boolean f79004b;

        /* JADX INFO: renamed from: c */
        public int f79005c;

        /* JADX INFO: renamed from: d */
        public int f79006d;

        /* JADX INFO: renamed from: e */
        public ViewGroup f79007e;

        /* JADX INFO: renamed from: f */
        public ViewGroup f79008f;
    }

    /* JADX INFO: renamed from: K */
    public static void m29988K(C23665v c23665v) {
        int visibility = c23665v.f79143b.getVisibility();
        HashMap map = c23665v.f79142a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = c23665v.f79143b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX INFO: renamed from: M */
    public static c m29989M(C23665v c23665v, C23665v c23665v2) {
        c cVar = new c();
        cVar.f79003a = false;
        cVar.f79004b = false;
        if (c23665v != null) {
            HashMap map = c23665v.f79142a;
            if (map.containsKey("android:visibility:visibility")) {
                cVar.f79005c = ((Integer) map.get("android:visibility:visibility")).intValue();
                cVar.f79007e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                cVar.f79005c = -1;
                cVar.f79007e = null;
            }
        } else {
            cVar.f79005c = -1;
            cVar.f79007e = null;
        }
        if (c23665v2 != null) {
            HashMap map2 = c23665v2.f79142a;
            if (map2.containsKey("android:visibility:visibility")) {
                cVar.f79006d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                cVar.f79008f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                cVar.f79006d = -1;
                cVar.f79008f = null;
            }
        } else {
            cVar.f79006d = -1;
            cVar.f79008f = null;
        }
        if (c23665v != null && c23665v2 != null) {
            int i10 = cVar.f79005c;
            int i11 = cVar.f79006d;
            if (i10 != i11 || cVar.f79007e != cVar.f79008f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f79004b = false;
                        cVar.f79003a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f79004b = true;
                        cVar.f79003a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f79008f == null) {
                        cVar.f79004b = false;
                        cVar.f79003a = true;
                        return cVar;
                    }
                    if (cVar.f79007e == null) {
                        cVar.f79004b = true;
                        cVar.f79003a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (c23665v == null && cVar.f79006d == 0) {
                cVar.f79004b = true;
                cVar.f79003a = true;
                return cVar;
            }
            if (c23665v2 == null && cVar.f79005c == 0) {
                cVar.f79004b = false;
                cVar.f79003a = true;
            }
        }
        return cVar;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        m29988K(c23665v);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0134  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0152  */
    /* JADX WARN: Code duplicated, block: B:63:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f0  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (m29989M(m30026o(r3, false), m30028s(r3, false)).f79003a != false) goto L9;
     */
    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        boolean z10;
        View view;
        int i10;
        int i11;
        char c10;
        View view2;
        Animator animator;
        View view3;
        View view4;
        int id2;
        ImageView imageView;
        boolean zIsAttachedToWindow;
        boolean zIsAttachedToWindow2;
        ViewGroup viewGroup2;
        int i12;
        int iRound;
        Bitmap bitmapCreateBitmap;
        c cVarM29989M = m29989M(c23665v, c23665v2);
        if (cVarM29989M.f79003a && (cVarM29989M.f79007e != null || cVarM29989M.f79008f != null)) {
            int i13 = 0;
            if (!cVarM29989M.f79004b) {
                int i14 = cVarM29989M.f79006d;
                if ((this.f78991e0 & 2) == 2 && c23665v != null) {
                    View view5 = c23665v2 != null ? c23665v2.f79143b : null;
                    View view6 = c23665v.f79143b;
                    View view7 = (View) view6.getTag(R.id.save_overlay_view);
                    if (view7 != null) {
                        i10 = i14;
                        i11 = 0;
                        i13 = 1;
                        c10 = 1;
                        view3 = null;
                        animator = null;
                    } else {
                        if (view5 == null || view5.getParent() == null) {
                            if (view5 != null) {
                                z10 = false;
                            }
                            view = null;
                            if (!z10) {
                                i10 = i14;
                                i11 = 0;
                                c10 = 1;
                                view2 = view;
                                animator = null;
                                view7 = view5;
                                i13 = i11;
                                view3 = view2;
                            } else if (view6.getParent() == null) {
                                i10 = i14;
                                i11 = 0;
                                c10 = 1;
                                view3 = view;
                                animator = null;
                                view7 = view6;
                            } else {
                                if (view6.getParent() instanceof View) {
                                    view4 = (View) view6.getParent();
                                    animator = null;
                                    i11 = 0;
                                    if (m29989M(m30028s(view4, true), m30026o(view4, true)).f79003a) {
                                        i10 = i14;
                                        c10 = 1;
                                        view2 = view;
                                        id2 = view4.getId();
                                        if (view4.getParent() == null && id2 != -1) {
                                            viewGroup.findViewById(id2);
                                        }
                                    } else {
                                        Matrix matrix = new Matrix();
                                        matrix.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        C23667x.a aVar = C23667x.f79149a;
                                        view6.transformMatrixToGlobal(matrix);
                                        viewGroup.transformMatrixToLocal(matrix);
                                        RectF rectF = new RectF(0.0f, 0.0f, view6.getWidth(), view6.getHeight());
                                        matrix.mapRect(rectF);
                                        int iRound2 = Math.round(rectF.left);
                                        int iRound3 = Math.round(rectF.top);
                                        c10 = 1;
                                        int iRound4 = Math.round(rectF.right);
                                        int iRound5 = Math.round(rectF.bottom);
                                        imageView = new ImageView(view6.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view6.isAttachedToWindow();
                                        zIsAttachedToWindow2 = viewGroup.isAttachedToWindow();
                                        if (zIsAttachedToWindow) {
                                            viewGroup2 = null;
                                            i12 = 0;
                                        } else {
                                            if (zIsAttachedToWindow2) {
                                                viewGroup2 = (ViewGroup) view6.getParent();
                                                int iIndexOfChild = viewGroup2.indexOfChild(view6);
                                                C24861E.m30916a(viewGroup, view6);
                                                i12 = iIndexOfChild;
                                            } else {
                                                i10 = i14;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, C16311C.BUFFER_FLAG_ENCRYPTED));
                                            imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                            view7 = imageView;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF.width());
                                        i10 = i14;
                                        int iRound6 = Math.round(rectF.height());
                                        if (iRound > 0 || iRound6 <= 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                            int iRound7 = Math.round(iRound * fMin);
                                            int iRound8 = Math.round(iRound6 * fMin);
                                            matrix.postTranslate(-rectF.left, -rectF.top);
                                            matrix.postScale(fMin, fMin);
                                            Picture picture = new Picture();
                                            Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                            canvasBeginRecording.concat(matrix);
                                            view6.draw(canvasBeginRecording);
                                            picture.endRecording();
                                            bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view6);
                                            viewGroup2.addView(view6, i12);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, C16311C.BUFFER_FLAG_ENCRYPTED));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view7 = imageView;
                                    }
                                    i13 = i11;
                                    view3 = view2;
                                } else {
                                    i10 = i14;
                                    i11 = 0;
                                    c10 = 1;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view5;
                                i13 = i11;
                                view3 = view2;
                            }
                        } else {
                            if (i14 == 4 || view6 == view5) {
                                view = view5;
                                z10 = false;
                                view5 = null;
                            }
                            if (!z10) {
                                i10 = i14;
                                i11 = 0;
                                c10 = 1;
                                view2 = view;
                                animator = null;
                                view7 = view5;
                                i13 = i11;
                                view3 = view2;
                            } else if (view6.getParent() == null) {
                                i10 = i14;
                                i11 = 0;
                                c10 = 1;
                                view3 = view;
                                animator = null;
                                view7 = view6;
                            } else {
                                if (view6.getParent() instanceof View) {
                                    view4 = (View) view6.getParent();
                                    animator = null;
                                    i11 = 0;
                                    if (m29989M(m30028s(view4, true), m30026o(view4, true)).f79003a) {
                                        Matrix matrix2 = new Matrix();
                                        matrix2.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        C23667x.a aVar2 = C23667x.f79149a;
                                        view6.transformMatrixToGlobal(matrix2);
                                        viewGroup.transformMatrixToLocal(matrix2);
                                        RectF rectF2 = new RectF(0.0f, 0.0f, view6.getWidth(), view6.getHeight());
                                        matrix2.mapRect(rectF2);
                                        int iRound9 = Math.round(rectF2.left);
                                        int iRound10 = Math.round(rectF2.top);
                                        c10 = 1;
                                        int iRound11 = Math.round(rectF2.right);
                                        int iRound12 = Math.round(rectF2.bottom);
                                        imageView = new ImageView(view6.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view6.isAttachedToWindow();
                                        zIsAttachedToWindow2 = viewGroup.isAttachedToWindow();
                                        if (zIsAttachedToWindow) {
                                            if (zIsAttachedToWindow2) {
                                                i10 = i14;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            } else {
                                                viewGroup2 = (ViewGroup) view6.getParent();
                                                int iIndexOfChild2 = viewGroup2.indexOfChild(view6);
                                                C24861E.m30916a(viewGroup, view6);
                                                i12 = iIndexOfChild2;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, C16311C.BUFFER_FLAG_ENCRYPTED));
                                            imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                            view7 = imageView;
                                        } else {
                                            viewGroup2 = null;
                                            i12 = 0;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF2.width());
                                        i10 = i14;
                                        int iRound13 = Math.round(rectF2.height());
                                        if (iRound > 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view6);
                                            viewGroup2.addView(view6, i12);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, C16311C.BUFFER_FLAG_ENCRYPTED));
                                        imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                        view7 = imageView;
                                    } else {
                                        i10 = i14;
                                        c10 = 1;
                                        view2 = view;
                                        id2 = view4.getId();
                                        if (view4.getParent() == null) {
                                            viewGroup.findViewById(id2);
                                        }
                                    }
                                    i13 = i11;
                                    view3 = view2;
                                } else {
                                    i10 = i14;
                                    i11 = 0;
                                    c10 = 1;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view5;
                                i13 = i11;
                                view3 = view2;
                            }
                        }
                        z10 = true;
                        view5 = null;
                        view = null;
                        if (!z10) {
                            i10 = i14;
                            i11 = 0;
                            c10 = 1;
                            view2 = view;
                            animator = null;
                            view7 = view5;
                            i13 = i11;
                            view3 = view2;
                        } else if (view6.getParent() == null) {
                            i10 = i14;
                            i11 = 0;
                            c10 = 1;
                            view3 = view;
                            animator = null;
                            view7 = view6;
                        } else {
                            if (view6.getParent() instanceof View) {
                                view4 = (View) view6.getParent();
                                animator = null;
                                i11 = 0;
                                if (m29989M(m30028s(view4, true), m30026o(view4, true)).f79003a) {
                                    Matrix matrix3 = new Matrix();
                                    matrix3.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                    C23667x.a aVar3 = C23667x.f79149a;
                                    view6.transformMatrixToGlobal(matrix3);
                                    viewGroup.transformMatrixToLocal(matrix3);
                                    RectF rectF3 = new RectF(0.0f, 0.0f, view6.getWidth(), view6.getHeight());
                                    matrix3.mapRect(rectF3);
                                    int iRound14 = Math.round(rectF3.left);
                                    int iRound15 = Math.round(rectF3.top);
                                    c10 = 1;
                                    int iRound16 = Math.round(rectF3.right);
                                    int iRound17 = Math.round(rectF3.bottom);
                                    imageView = new ImageView(view6.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    zIsAttachedToWindow = view6.isAttachedToWindow();
                                    zIsAttachedToWindow2 = viewGroup.isAttachedToWindow();
                                    if (zIsAttachedToWindow) {
                                        if (zIsAttachedToWindow2) {
                                            i10 = i14;
                                            view2 = view;
                                            bitmapCreateBitmap = null;
                                        } else {
                                            viewGroup2 = (ViewGroup) view6.getParent();
                                            int iIndexOfChild3 = viewGroup2.indexOfChild(view6);
                                            C24861E.m30916a(viewGroup, view6);
                                            i12 = iIndexOfChild3;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, C16311C.BUFFER_FLAG_ENCRYPTED));
                                        imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                        view7 = imageView;
                                    } else {
                                        viewGroup2 = null;
                                        i12 = 0;
                                    }
                                    view2 = view;
                                    iRound = Math.round(rectF3.width());
                                    i10 = i14;
                                    int iRound18 = Math.round(rectF3.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (!zIsAttachedToWindow) {
                                        viewGroup.getOverlay().remove(view6);
                                        viewGroup2.addView(view6, i12);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, C16311C.BUFFER_FLAG_ENCRYPTED));
                                    imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                    view7 = imageView;
                                } else {
                                    i10 = i14;
                                    c10 = 1;
                                    view2 = view;
                                    id2 = view4.getId();
                                    if (view4.getParent() == null) {
                                        viewGroup.findViewById(id2);
                                    }
                                }
                                i13 = i11;
                                view3 = view2;
                            } else {
                                i10 = i14;
                                i11 = 0;
                                c10 = 1;
                                view2 = view;
                                animator = null;
                            }
                            view7 = view5;
                            i13 = i11;
                            view3 = view2;
                        }
                    }
                    if (view7 == null) {
                        if (view3 == null) {
                            return animator;
                        }
                        int visibility = view3.getVisibility();
                        C23667x.a aVar4 = C23667x.f79149a;
                        view3.setTransitionVisibility(i11);
                        ObjectAnimator objectAnimatorM30000N = ((C23649f) this).m30000N(view3, C23649f.m29999O(c23665v, 1.0f), 0.0f);
                        if (objectAnimatorM30000N == null) {
                            view3.setTransitionAlpha(C23649f.m29999O(c23665v2, 1.0f));
                        }
                        if (objectAnimatorM30000N == null) {
                            view3.setTransitionVisibility(visibility);
                            return objectAnimatorM30000N;
                        }
                        a aVar5 = new a(view3, i10);
                        objectAnimatorM30000N.addListener(aVar5);
                        m30027p().m30017a(aVar5);
                        return objectAnimatorM30000N;
                    }
                    if (i13 == 0) {
                        int[] iArr = (int[]) c23665v.f79142a.get("android:visibility:screenLocation");
                        int i15 = iArr[i11];
                        int i16 = iArr[c10];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view7.offsetLeftAndRight((i15 - iArr2[i11]) - view7.getLeft());
                        view7.offsetTopAndBottom((i16 - iArr2[c10]) - view7.getTop());
                        C24861E.m30916a(viewGroup, view7);
                    }
                    C23667x.a aVar6 = C23667x.f79149a;
                    ObjectAnimator objectAnimatorM30000N2 = ((C23649f) this).m30000N(view7, C23649f.m29999O(c23665v, 1.0f), 0.0f);
                    if (objectAnimatorM30000N2 == null) {
                        view7.setTransitionAlpha(C23649f.m29999O(c23665v2, 1.0f));
                    }
                    if (i13 == 0) {
                        if (objectAnimatorM30000N2 == null) {
                            viewGroup.getOverlay().remove(view7);
                            return objectAnimatorM30000N2;
                        }
                        view6.setTag(R.id.save_overlay_view, view7);
                        b bVar = new b(viewGroup, view7, view6);
                        objectAnimatorM30000N2.addListener(bVar);
                        objectAnimatorM30000N2.addPauseListener(bVar);
                        m30027p().m30017a(bVar);
                    }
                    return objectAnimatorM30000N2;
                }
            } else if ((this.f78991e0 & 1) == 1 && c23665v2 != null) {
                View view8 = c23665v2.f79143b;
                if (c23665v == null) {
                    View view9 = (View) view8.getParent();
                }
                C23667x.a aVar7 = C23667x.f79149a;
                return ((C23649f) this).m30000N(view8, C23649f.m29999O(c23665v, 0.0f), 1.0f);
            }
        }
        return null;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: r */
    public final String[] mo25124r() {
        return f78990f0;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: t */
    public final boolean mo29990t(C23665v c23665v, C23665v c23665v2) {
        if (c23665v == null && c23665v2 == null) {
            return false;
        }
        if (c23665v != null && c23665v2 != null && c23665v2.f79142a.containsKey("android:visibility:visibility") != c23665v.f79142a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM29989M = m29989M(c23665v, c23665v2);
        if (cVarM29989M.f79003a) {
            return cVarM29989M.f79005c == 0 || cVarM29989M.f79006d == 0;
        }
        return false;
    }
}
