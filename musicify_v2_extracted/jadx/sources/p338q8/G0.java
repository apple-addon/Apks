package p338q8;

import F9.o;
import H.C1151a;
import Nj.C1708k0;
import Nj.Y;
import Rc.z;
import Uj.q;
import Z6.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.paging.AbstractC2935h;
import androidx.paging.C2934g;
import androidx.paging.C2947u;
import androidx.paging.T;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.Carousel;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.G;
import com.apple.android.music.common.InterfaceC3450b;
import com.apple.android.music.common.N;
import com.apple.android.music.common.P0;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.SnappyGridLayoutManager;
import com.apple.android.music.common.r;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.extensions.Delegator;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.F;
import com.apple.android.music.utils.K;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p119f8.g;
import p199j7.a;
import p202ja.L0;
import p244lc.d;
import p244lc.e;
import p244lc.h;
import p244lc.i;
import p244lc.j;
import p244lc.k;
import p244lc.l;
import p244lc.m;
import p244lc.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DateFormat f69971a = DateFormat.getDateInstance(1, Resources.getSystem().getConfiguration().locale);

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69979a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            f69979a = iArr;
            try {
                iArr[SocialProfileStatus.PROFILE_SELF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69979a[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69979a[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69979a[SocialProfileStatus.PROFILE_BLOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69979a[SocialProfileStatus.PROFILE_NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c MULTIPLY_SHOWCASE;
        public static final c NONE;
        public static final c SOCIAL_PROFILE;

        static {
            c cVar = new c("NONE", 0);
            NONE = cVar;
            c cVar2 = new c("SOCIAL_PROFILE", 1);
            SOCIAL_PROFILE = cVar2;
            c cVar3 = new c("MULTIPLY_SHOWCASE", 2);
            MULTIPLY_SHOWCASE = cVar3;
            $VALUES = new c[]{cVar, cVar2, cVar3};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    public static void A(View view, float f10, float f11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (f10 == marginLayoutParams.topMargin && f11 == marginLayoutParams.bottomMargin) {
            return;
        }
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, Math.round(f10), marginLayoutParams.rightMargin, Math.round(f11));
        view.setLayoutParams(marginLayoutParams);
    }

    public static void B(View view, float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), f10 != 0.0f ? Math.round(f10) : view.getPaddingTop(), view.getPaddingRight(), f11 != 0.0f ? Math.round(f11) : view.getPaddingBottom());
    }

    public static void C(CustomTextView customTextView, CollectionItemView collectionItemView) {
        String title;
        if (collectionItemView == null || (title = collectionItemView.getTitle()) == null) {
            return;
        }
        if (title.equals(customTextView.getResources().getString(R.string.menu_new_playlist))) {
            customTextView.setTextColor(customTextView.getResources().getColor(R.color.color_primary));
        } else {
            customTextView.setTextColor(customTextView.getResources().getColor(R.color.label_color));
        }
    }

    public static void D(TextView textView, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            textView.setGravity(EnumC3607i0.e(collectionItemView) == EnumC3607i0.CIRCLE ? 1 : 8388611);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0292  */
    /* JADX WARN: Code duplicated, block: B:129:0x029c  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:157:0x033b  */
    /* JADX WARN: Code duplicated, block: B:175:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:176:0x03be  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:183:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:236:0x0534  */
    /* JADX WARN: Code duplicated, block: B:239:0x054b  */
    /* JADX WARN: Code duplicated, block: B:242:0x0559  */
    /* JADX WARN: Code duplicated, block: B:245:0x0569  */
    /* JADX WARN: Code duplicated, block: B:248:0x0579  */
    /* JADX WARN: Code duplicated, block: B:251:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:253:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:256:0x0600  */
    /* JADX WARN: Code duplicated, block: B:265:0x0637  */
    /* JADX WARN: Code duplicated, block: B:267:0x063e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x0193  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static void E(InterfaceC6171w0 interfaceC6171w0, RecyclerView recyclerView, f fVar, g gVar, RecyclerView.t tVar, int i10, int i11) {
        C3568x hVar;
        int kind;
        boolean zIsCompact;
        HashMap mapA;
        String str;
        RecyclerView.n carouselConfiguringLayoutManager;
        float f10;
        int dimensionPixelSize;
        int i12;
        RecyclerView.n carouselConfiguringLayoutManager2;
        boolean zW;
        int iG;
        Z6.a eVar;
        AbstractC2935h.b fVar2;
        Z6.a aVar;
        Context context;
        R0 r10;
        R0 r0F;
        ViewDataBinding viewDataBindingD;
        int i13;
        int i14;
        CarouselConfiguringLayoutManager carouselConfiguringLayoutManager3;
        int dimensionPixelSize2;
        int i15;
        if (fVar == null) {
            return;
        }
        recyclerView.setRecycledViewPool(tVar);
        if (i10 == 1) {
            hVar = new h();
        } else if (i10 == 300) {
            hVar = new p244lc.c();
        } else if (i10 == 5 || i10 == 6) {
            hVar = new h();
        } else if (i10 == 7) {
            hVar = new e();
        } else if (i10 == 14) {
            hVar = new p244lc.b();
        } else if (i10 == 15) {
            hVar = new p244lc.f();
        } else if (i10 == 201) {
            hVar = new h();
        } else if (i10 != 202) {
            switch (i10) {
                case 9:
                    hVar = new p244lc.b();
                    break;
                case 10:
                    hVar = new i();
                    break;
                case 11:
                    hVar = new n();
                    break;
                case 12:
                    hVar = new p244lc.a();
                    break;
                default:
                    switch (i10) {
                        case 18:
                            hVar = new C3568x(R.layout.feature_b_vertical);
                            break;
                        case 19:
                            hVar = new C3568x(R.layout.social_swiping_grid_item);
                            break;
                        case 20:
                        case 28:
                            hVar = new h();
                            break;
                        case 21:
                            d dVar = new d();
                            dVar.f64333c = new e();
                            hVar = dVar;
                            break;
                        case 22:
                            hVar = new m();
                            break;
                        case 23:
                            hVar = new j();
                            break;
                        case 24:
                            hVar = new l();
                            break;
                        case 25:
                            hVar = new k();
                            break;
                        case 26:
                            hVar = new C3568x(R.layout.stacked_grid_f_video);
                            break;
                        case 27:
                            hVar = new p244lc.g();
                            break;
                        default:
                            switch (i10) {
                                case BR.showcaseTimeCaption /* 397 */:
                                case BR.shuffleActionAllowed /* 398 */:
                                case BR.sideImage /* 399 */:
                                    hVar = new com.apple.android.music.shows.e(false);
                                    break;
                                case BR.sidePadding /* 400 */:
                                    hVar = new i();
                                    break;
                                case 401:
                                    i iVar = new i();
                                    iVar.f64334c = 2;
                                    hVar = iVar;
                                    break;
                                default:
                                    hVar = null;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            hVar = new com.apple.android.music.browse.h(1);
        }
        boolean z10 = fVar instanceof PageModule;
        if (z10) {
            PageModule pageModule = (PageModule) fVar;
            zIsCompact = pageModule.isCompact();
            kind = pageModule.getKind();
            String recoId = pageModule.getRecoId();
            mapA = com.apple.android.music.metrics.b.a(pageModule, i11, null, null, null, null);
            str = recoId;
        } else {
            kind = 315;
            zIsCompact = false;
            mapA = null;
            str = null;
        }
        interfaceC6171w0.getClass();
        R6.b bVar = W2.f71416a;
        i1.f51301b.getClass();
        K kX = i1.x();
        if (kX == K.FOLDABLE) {
            Integer numY = i1.y();
            kX = numY != null ? numY.intValue() >= 600 ? K.TABLET : K.PHONE : null;
        }
        if (kX == K.TABLET) {
            int integer = recyclerView.getContext().getResources().getInteger(R.integer.grid_b_column_count);
            recyclerView.getContext().getResources().getInteger(R.integer.grid_c_column_count);
            int integer2 = recyclerView.getContext().getResources().getInteger(R.integer.grid_b_span_count);
            int contentType = fVar.getItemCount() > 0 ? fVar.getItemAtIndex(0).getContentType() : 0;
            if (i10 == 1) {
                if (contentType != 0) {
                    i14 = 2;
                } else {
                    i14 = 1;
                }
            } else if (i10 == 9) {
                i14 = 2;
            } else if (i10 != 11) {
                if (i10 != 21 && i10 != 399 && i10 != 401) {
                    if (i10 != 6) {
                        if (i10 != 7) {
                            if (i10 != 13 && i10 != 14) {
                                i14 = 1;
                            }
                        } else if (contentType != 0) {
                            i14 = 1;
                        }
                    } else if (contentType != 2 && contentType != 14 && contentType != 31) {
                        i14 = 1;
                    }
                }
                i14 = 2;
            } else {
                i14 = 3;
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            int integer3 = AppleMusicApplication.a.a().getResources().getInteger(R.integer.grid_a_column_count);
            int integer4 = AppleMusicApplication.a.a().getResources().getInteger(R.integer.grid_b_column_count);
            int integer5 = AppleMusicApplication.a.a().getResources().getInteger(R.integer.grid_c_column_count);
            if (i10 == 5) {
                integer3 = integer5;
            } else if (i10 != 12) {
                integer3 = integer4;
            }
            if (i10 == 1) {
                carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer3 / i14, recyclerView.getContext());
            } else if (i10 != 18) {
                if (i10 == 6) {
                    carouselConfiguringLayoutManager3 = new CarouselConfiguringLayoutManager(recyclerView.getContext(), integer3 / i14, -1, 0, -1, 0, -1, null, bVar);
                } else if (i10 == 7) {
                    carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer / 2.0f, recyclerView.getContext());
                } else if (i10 == 201) {
                    recyclerView.getContext();
                    carouselConfiguringLayoutManager = new GridLayoutManager(integer3);
                } else if (i10 != 202) {
                    switch (i10) {
                        case 9:
                        case 13:
                            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer / 2.0f, recyclerView.getContext());
                            break;
                        case 10:
                            recyclerView.getContext();
                            carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                            break;
                        case 11:
                            carouselConfiguringLayoutManager2 = new CarouselConfiguringLayoutManager(Math.max(integer / integer2, 1.0f), recyclerView.getContext());
                            break;
                        case 12:
                            Context context2 = recyclerView.getContext();
                            float f11 = integer3 / i14;
                            Context context3 = recyclerView.getContext();
                            int dimensionPixelSize3 = (context3 == null ? 0 : context3.getResources().getDimensionPixelSize(R.dimen.endMargin)) - (context3 == null ? 0 : context3.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16));
                            Context context4 = recyclerView.getContext();
                            if (context4 == null) {
                                i15 = 0;
                            } else {
                                int dimensionPixelSize4 = context4.getResources().getDimensionPixelSize(R.dimen.endMargin);
                                if (f1.j(context4)) {
                                    dimensionPixelSize4 /= 2;
                                    dimensionPixelSize2 = context4.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
                                } else {
                                    dimensionPixelSize2 = dimensionPixelSize4 / 2;
                                }
                                i15 = dimensionPixelSize2 + dimensionPixelSize4;
                            }
                            carouselConfiguringLayoutManager3 = new CarouselConfiguringLayoutManager(context2, f11, dimensionPixelSize3, 0, -1, 0, -1, Integer.valueOf(i15), bVar);
                            break;
                        case 14:
                            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer3 / i14, recyclerView.getContext());
                            break;
                        default:
                            switch (i10) {
                                case 20:
                                    recyclerView.getContext();
                                    carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                                    break;
                                case 21:
                                    carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer / 2.0f, recyclerView.getContext());
                                    break;
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                    carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer3 / i14, recyclerView.getContext());
                                    break;
                                default:
                                    switch (i10) {
                                        case BR.showcaseTimeCaption /* 397 */:
                                        case BR.shuffleActionAllowed /* 398 */:
                                            recyclerView.getContext();
                                            carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                                            break;
                                        case BR.sideImage /* 399 */:
                                        case 401:
                                            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer / 2.0f, recyclerView.getContext());
                                            break;
                                        case BR.sidePadding /* 400 */:
                                            recyclerView.getContext();
                                            carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                                            break;
                                        default:
                                            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer3, recyclerView.getContext());
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    recyclerView.getContext();
                    carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                }
                carouselConfiguringLayoutManager2 = carouselConfiguringLayoutManager3;
            } else {
                recyclerView.getContext();
                carouselConfiguringLayoutManager = new LinearLayoutManager(1);
            }
            if ((carouselConfiguringLayoutManager2 instanceof SnappyGridLayoutManager) || fVar.getItemCount() <= 0) {
                zW = false;
            } else {
                boolean zN = interfaceC6171w0.n(fVar);
                int i16 = f1.g().widthPixels;
                int i17 = SnappyGridLayoutManager.f40653Y;
                float f12 = 0;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) ((f12 / f12) - f12), C.BUFFER_FLAG_ENCRYPTED);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(1073741823, 0);
                if (zN && (fVar instanceof ItemWrapper)) {
                    ItemWrapper itemWrapper = (ItemWrapper) fVar;
                    if (itemWrapper.getSourceItem() instanceof PageModule) {
                        ((PageModule) itemWrapper.getSourceItem()).setTrackChartViewItemCount(4);
                    }
                }
                if (zN) {
                    int iA = hVar.a(fVar.getGroupedCollectionItemAtIndex(0).get(0));
                    viewDataBindingD = iA != 0 ? androidx.databinding.g.d(LayoutInflater.from(recyclerView.getContext()), iA, new FrameLayout(recyclerView.getContext()), true, interfaceC6171w0) : null;
                    viewDataBindingD.j0(45, interfaceC6171w0);
                    viewDataBindingD.j0(85, fVar.getGroupedCollectionItemAtIndex(0));
                } else {
                    CollectionItemView itemAtIndex = fVar.getItemAtIndex(0);
                    int iA2 = hVar.a(itemAtIndex);
                    viewDataBindingD = iA2 != 0 ? androidx.databinding.g.d(LayoutInflater.from(recyclerView.getContext()), iA2, new FrameLayout(recyclerView.getContext()), true, interfaceC6171w0) : null;
                    viewDataBindingD.j0(92, itemAtIndex);
                    if (itemAtIndex instanceof PageModule) {
                        kind = itemAtIndex.getKind();
                    }
                }
                viewDataBindingD.n();
                View view = viewDataBindingD.f30564d;
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    ArrayList arrayList = new ArrayList();
                    int childCount = viewGroup.getChildCount();
                    for (int i18 = 0; i18 < childCount; i18++) {
                        arrayList.add(viewGroup.getChildAt(i18));
                    }
                    for (int i19 = 0; i19 < arrayList.size(); i19 = i13 + 1) {
                        View view2 = (View) arrayList.get(i19);
                        if (view2 instanceof TextView) {
                            TextView textView = (TextView) view2;
                            i13 = i19;
                            if (textView.getMaxLines() != Integer.MAX_VALUE) {
                                textView.setText(R.string.lorem_ipsum);
                            }
                        } else {
                            i13 = i19;
                        }
                        if (view2 instanceof ViewGroup) {
                            ViewGroup viewGroup2 = (ViewGroup) view2;
                            int childCount2 = viewGroup2.getChildCount();
                            for (int i20 = 0; i20 < childCount2; i20++) {
                                arrayList.add(viewGroup2.getChildAt(i20));
                            }
                        }
                    }
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                zW = false;
                recyclerView.getLayoutParams().height = Math.max(0, view.getMeasuredHeight());
            }
            int i21 = kind;
            T.d.a aVar2 = new T.d.a();
            aVar2.f32621d = zW;
            aVar2.b(5);
            T.d dVarA = aVar2.a();
            iG = interfaceC6171w0.g();
            if (z10) {
                zW = interfaceC6171w0.w((PageModule) fVar);
            }
            if (interfaceC6171w0.n(fVar)) {
                eVar = new Z6.g(recyclerView.getContext(), hVar, p119f8.d.f58007a);
                if (!zW) {
                    iG = Log.LOG_LEVEL_OFF;
                }
                Z7.h hVar2 = new Z7.h();
                hVar2.f28247a = fVar;
                hVar2.f28248b = iG;
                fVar2 = hVar2;
            } else {
                eVar = new Z6.e(recyclerView.getContext(), hVar);
                fVar2 = new Z7.f(fVar, zW, iG);
            }
            AbstractC2935h.b bVar2 = fVar2;
            aVar = eVar;
            AbstractC2935h dataSource = bVar2.a();
            kotlin.jvm.internal.l.g(dataSource, "dataSource");
            C1708k0 c1708k0 = C1708k0.f13636a;
            Xj.c cVar = Y.f13596a;
            Xj.b bVar3 = Xj.b.f26480b;
            C2947u c2947u = new C2947u(bVar3, dataSource);
            c2947u.a(dVarA.f32614a);
            int i22 = T.f32604k;
            C2934g c2934gA = T.c.a(q.f22955a.z0(), bVar3, c1708k0, null, dVarA, null, c2947u, null);
            aVar.f20916d.d(c2934gA);
            r rVar = (r) interfaceC6171w0.f(recyclerView.getContext(), fVar);
            rVar.l(new a(fVar, bVar2, dVarA, aVar, gVar, i11, c2934gA));
            rVar.i0(fVar);
            aVar.f28192g = rVar;
            aVar.l = rVar;
            context = recyclerView.getContext();
            aVar.f28193h = interfaceC6171w0;
            if (aVar.f28192g == null) {
                r0F = interfaceC6171w0.f(context, fVar);
                aVar.f28192g = r0F;
                if (r0F == null) {
                    aVar.f28192g = new r(context, fVar);
                }
            }
            aVar.f28194i = i21;
            aVar.f28196k = str;
            r10 = aVar.f28192g;
            if (r10 != null) {
                r10.p(mapA);
            }
            if ((carouselConfiguringLayoutManager2 instanceof CarouselConfiguringLayoutManager) || !(recyclerView instanceof AbsolutePeekCarousel)) {
                recyclerView.setLayoutManager(carouselConfiguringLayoutManager2);
                if (i10 == 18) {
                    recyclerView.getRecycledViewPool().a();
                }
            } else {
                AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) recyclerView;
                CarouselConfiguringLayoutManager carouselConfiguringLayoutManager4 = (CarouselConfiguringLayoutManager) carouselConfiguringLayoutManager2;
                absolutePeekCarousel.setNumViewsToShowOnScreen(carouselConfiguringLayoutManager4.f41713M);
                Integer num = carouselConfiguringLayoutManager4.f41719X;
                if (num != null) {
                    absolutePeekCarousel.setPeek(num.intValue());
                }
                absolutePeekCarousel.setPadding(new Carousel.b(carouselConfiguringLayoutManager4.f41714Q, carouselConfiguringLayoutManager4.f41715T, carouselConfiguringLayoutManager4.f41716U, carouselConfiguringLayoutManager4.f41717V, carouselConfiguringLayoutManager4.f41718W));
            }
            recyclerView.setAdapter(aVar);
        }
        boolean z11 = fVar.getItemCount() <= 0 || EnumC3607i0.e(fVar.getItemAtIndex(0)) == EnumC3607i0.SQUARE;
        if (i10 == 1) {
            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(zIsCompact ? 3.0f : 2.0f, recyclerView.getContext());
        } else if (i10 == 5) {
            Context context5 = recyclerView.getContext();
            if (zIsCompact || z11) {
                f10 = 2.0f;
            } else {
                f10 = 3.0f;
            }
            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(f10, context5);
        } else if (i10 == 7) {
            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(1.0f, recyclerView.getContext());
        } else if (i10 == 201) {
            recyclerView.getContext();
            carouselConfiguringLayoutManager = new GridLayoutManager(2);
        } else if (i10 != 202) {
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 14:
                    carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(1.0f, recyclerView.getContext());
                    break;
                case 10:
                    recyclerView.getContext();
                    carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                    break;
                case 12:
                    Context context6 = recyclerView.getContext();
                    Context context7 = recyclerView.getContext();
                    int dimensionPixelSize5 = (context7 == null ? 0 : context7.getResources().getDimensionPixelSize(R.dimen.endMargin)) - (context7 == null ? 0 : context7.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16));
                    Context context8 = recyclerView.getContext();
                    if (context8 == null) {
                        i12 = 0;
                    } else {
                        int dimensionPixelSize6 = context8.getResources().getDimensionPixelSize(R.dimen.endMargin);
                        if (f1.j(context8)) {
                            dimensionPixelSize6 /= 2;
                            dimensionPixelSize = context8.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
                        } else {
                            dimensionPixelSize = dimensionPixelSize6 / 2;
                        }
                        i12 = dimensionPixelSize + dimensionPixelSize6;
                    }
                    Integer numValueOf = Integer.valueOf(i12);
                    kotlin.jvm.internal.l.g(context6, "context");
                    carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(context6, 1.0f, dimensionPixelSize5, numValueOf, 256);
                    break;
                default:
                    switch (i10) {
                        case 18:
                            recyclerView.getContext();
                            carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                            break;
                        case 19:
                            Context context9 = recyclerView.getContext();
                            if (zIsCompact) {
                                f10 = 2.0f;
                            } else {
                                f10 = 2.0f;
                            }
                            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(f10, context9);
                            break;
                        case 20:
                            recyclerView.getContext();
                            carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                            break;
                        default:
                            switch (i10) {
                                case BR.showcaseTimeCaption /* 397 */:
                                case BR.shuffleActionAllowed /* 398 */:
                                    recyclerView.getContext();
                                    carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                                    break;
                                case BR.sideImage /* 399 */:
                                case 401:
                                    break;
                                case BR.sidePadding /* 400 */:
                                    recyclerView.getContext();
                                    carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                                    break;
                                default:
                                    carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(2.0f, recyclerView.getContext());
                                    break;
                            }
                        case 21:
                            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(1.0f, recyclerView.getContext());
                            break;
                    }
                    break;
            }
        } else {
            recyclerView.getContext();
            carouselConfiguringLayoutManager = new LinearLayoutManager(1);
        }
        carouselConfiguringLayoutManager2 = carouselConfiguringLayoutManager;
        if (carouselConfiguringLayoutManager2 instanceof SnappyGridLayoutManager) {
            zW = false;
        } else {
            zW = false;
        }
        int i23 = kind;
        T.d.a aVar3 = new T.d.a();
        aVar3.f32621d = zW;
        aVar3.b(5);
        T.d dVarA2 = aVar3.a();
        iG = interfaceC6171w0.g();
        if (z10) {
            zW = interfaceC6171w0.w((PageModule) fVar);
        }
        if (interfaceC6171w0.n(fVar)) {
            eVar = new Z6.g(recyclerView.getContext(), hVar, p119f8.d.f58007a);
            if (!zW) {
                iG = Log.LOG_LEVEL_OFF;
            }
            Z7.h hVar3 = new Z7.h();
            hVar3.f28247a = fVar;
            hVar3.f28248b = iG;
            fVar2 = hVar3;
        } else {
            eVar = new Z6.e(recyclerView.getContext(), hVar);
            fVar2 = new Z7.f(fVar, zW, iG);
        }
        AbstractC2935h.b bVar4 = fVar2;
        aVar = eVar;
        AbstractC2935h dataSource2 = bVar4.a();
        kotlin.jvm.internal.l.g(dataSource2, "dataSource");
        C1708k0 c1708k1 = C1708k0.f13636a;
        Xj.c cVar2 = Y.f13596a;
        Xj.b bVar5 = Xj.b.f26480b;
        C2947u c2947u2 = new C2947u(bVar5, dataSource2);
        c2947u2.a(dVarA2.f32614a);
        int i24 = T.f32604k;
        C2934g c2934gA2 = T.c.a(q.f22955a.z0(), bVar5, c1708k1, null, dVarA2, null, c2947u2, null);
        aVar.f20916d.d(c2934gA2);
        r rVar2 = (r) interfaceC6171w0.f(recyclerView.getContext(), fVar);
        rVar2.l(new a(fVar, bVar4, dVarA2, aVar, gVar, i11, c2934gA2));
        rVar2.i0(fVar);
        aVar.f28192g = rVar2;
        aVar.l = rVar2;
        context = recyclerView.getContext();
        aVar.f28193h = interfaceC6171w0;
        if (aVar.f28192g == null) {
            r0F = interfaceC6171w0.f(context, fVar);
            aVar.f28192g = r0F;
            if (r0F == null) {
                aVar.f28192g = new r(context, fVar);
            }
        }
        aVar.f28194i = i23;
        aVar.f28196k = str;
        r10 = aVar.f28192g;
        if (r10 != null) {
            r10.p(mapA);
        }
        if (carouselConfiguringLayoutManager2 instanceof CarouselConfiguringLayoutManager) {
            recyclerView.setLayoutManager(carouselConfiguringLayoutManager2);
            if (i10 == 18) {
                recyclerView.getRecycledViewPool().a();
            }
        } else {
            recyclerView.setLayoutManager(carouselConfiguringLayoutManager2);
            if (i10 == 18) {
                recyclerView.getRecycledViewPool().a();
            }
        }
        recyclerView.setAdapter(aVar);
    }

    public static boolean F(MediaEntity mediaEntity, boolean z10) {
        if (mediaEntity == null) {
            return false;
        }
        boolean zU = o.u(mediaEntity.getContentType());
        return (zU && !L0.d() && mediaEntity.isExplicit()) || (zU && z10 && !(mediaEntity.getLibraryAttributes() != null && mediaEntity.getLibraryAttributes().getIsDownloaded())) || !mediaEntity.isAvailable();
    }

    public static boolean G(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof SocialProfile) {
            SocialProfile socialProfile = (SocialProfile) collectionItemView;
            if (socialProfile.isVerified && socialProfile.networkBadgeUrl == null) {
                return true;
            }
            if (socialProfile.isPrivate && socialProfile.getSocialProfileFollowStatus() == SocialProfileStatus.PROFILE_SELF) {
                return true;
            }
        }
        return false;
    }

    public static void a(View view, String str) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.f30202G = str;
            view.setLayoutParams(bVar);
        }
    }

    public static int b(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PageModule) {
            PageModule pageModule = (PageModule) collectionItemView;
            if (pageModule.getSeparatorOverride() != null && (pageModule.getSeparatorOverride().equals(PageModule.SeparatorOverride.HIDDEN) || pageModule.getSeparatorOverride().equals(PageModule.SeparatorOverride.HIDE))) {
                return 4;
            }
        }
        return 0;
    }

    public static float c(float f10, Context context) {
        return context.getResources().getDimension(R.dimen.endMargin) - f10;
    }

    public static int d(SocialProfileStatus socialProfileStatus) {
        int i10 = b.f69979a[socialProfileStatus.ordinal()];
        if (i10 == 1) {
            return R.string.social_profile_state_self;
        }
        if (i10 == 2) {
            return R.string.social_profile_state_following;
        }
        if (i10 == 3) {
            return R.string.social_profile_state_follow_requested;
        }
        if (i10 != 4) {
            return i10 != 5 ? R.string.social_profile_state_not_following : R.string.social_profile_state_invite;
        }
        return R.string.social_profile_state_blocked;
    }

    public static int e(CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof SocialProfile)) {
            return 0;
        }
        SocialProfile socialProfile = (SocialProfile) collectionItemView;
        if (socialProfile.isVerified) {
            return R.drawable.social_verified_badge;
        }
        if (socialProfile.isPrivate) {
            return R.drawable.social_private_badge;
        }
        return 0;
    }

    public static String f(Context context, int i10, SocialProfileStatus socialProfileStatus, int i11, String str) {
        if (i10 != 37) {
            if (i10 == 13) {
                return str;
            }
            return null;
        }
        if (i11 == -1) {
            return context.getString(R.string.social_profile_state_not_following);
        }
        if (i11 == 0) {
            return context.getString(d(socialProfileStatus));
        }
        if (i11 != 1) {
            return null;
        }
        return socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED ? context.getString(R.string.social_profile_state_follow_requested) : context.getString(R.string.social_profile_state_following);
    }

    public static String g(Context context, CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() == 37) {
            SocialProfile socialProfile = (SocialProfile) collectionItemView;
            if (socialProfile.getSubTitle() != null) {
                return socialProfile.getSubTitle().startsWith(context.getString(R.string.account_handle_prefix)) ? socialProfile.getSubTitle() : context.getString(R.string.social_profile_handle_format, socialProfile.getSubTitle());
            }
            if (socialProfile.getSecondarySubTitle() != null) {
                return socialProfile.getSecondarySubTitle();
            }
            if (socialProfile.getCaption() != null) {
                return socialProfile.getCaption();
            }
            if (socialProfile.isPrivate) {
                return context.getResources().getString(R.string.social_private_profile_as_recommendation_subtitle);
            }
        }
        return null;
    }

    public static boolean h(String str, CollectionItemView collectionItemView) {
        boolean z10 = collectionItemView instanceof Delegator;
        Object item = collectionItemView;
        if (z10) {
            item = ((Delegator) collectionItemView).getItem();
        }
        if (!(item instanceof PlaylistCollectionItem)) {
            return false;
        }
        PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) item;
        return (playlistCollectionItem.isSmart() || playlistCollectionItem.isSmartGenius() || playlistCollectionItem.isHasCloudArtwork() || str != null || playlistCollectionItem.getArtworkToken() != null || playlistCollectionItem.isFolder()) ? false : true;
    }

    public static boolean i() {
        BagConfig bagConfigB = C1151a.b();
        return bagConfigB == null || bagConfigB.isInvoiceSettingsEnabled();
    }

    public static boolean j(CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof PageModule)) {
            return false;
        }
        PageModule pageModule = (PageModule) collectionItemView;
        if (collectionItemView.getContentType() == 11 && pageModule.getContentItems().size() < pageModule.getContentIds().size()) {
            return true;
        }
        if (pageModule.getKind() == 326) {
            if (TextUtils.isEmpty(pageModule.getRoomUrl())) {
                return false;
            }
            int totalItemCount = pageModule.getTotalItemCount();
            for (int i10 = 0; i10 < totalItemCount; i10++) {
                CollectionItemView itemAtIndex = pageModule.getItemAtIndex(i10);
                if ((itemAtIndex instanceof RadioStation) && ((RadioStation) itemAtIndex).getStreamType() == RadioStation.StreamType.HLS && itemAtIndex.getStationProviderName() != null) {
                    return false;
                }
            }
        }
        if (pageModule.getContentIds() == null || pageModule.getContentIds().size() > 8) {
            return true;
        }
        pageModule.getContentIds().size();
        return false;
    }

    public static void k(View view, String str) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.button_label);
            textView.setText(str);
            Locale.getDefault().getLanguage();
            textView.getViewTreeObserver().addOnGlobalLayoutListener(new H0(textView, str));
        }
    }

    public static boolean l(CollectionItemView collectionItemView) {
        collectionItemView.getContentType();
        return ((collectionItemView instanceof PageModule) && ((PageModule) collectionItemView).getTag() != null) || collectionItemView.getTitle() == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    public static void m(InterfaceC6171w0 interfaceC6171w0, View view, String str, CollectionItemView collectionItemView, p199j7.a aVar, EnumC3607i0 enumC3607i0, String[] strArr, Integer num, c cVar, float f10, ArtworkVariantType artworkVariantType) {
        ?? r23;
        ArtworkVariantType artworkVariantType2;
        boolean z10;
        String[] strArr2 = strArr;
        interfaceC6171w0.getClass();
        p179i7.k.a(view);
        if (view instanceof CustomImageView) {
            ((CustomImageView) view).k();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            com.bumptech.glide.l lVarC = com.bumptech.glide.c.b(contextA).c(contextA);
            lVarC.getClass();
            lVarC.n(new com.bumptech.glide.l.b(view));
        }
        if (view.getVisibility() == 8) {
            return;
        }
        if (!(view instanceof InterfaceC3450b)) {
            if (str == null || str.isEmpty() || !(view instanceof ImageView)) {
                return;
            }
            if (f10 > 0.0f) {
                com.bumptech.glide.c.e(view).s(str).a(new p015ad.h().E(new z(Math.round(f10)), true)).O((ImageView) view);
                return;
            } else {
                com.bumptech.glide.c.e(view).s(str).O((ImageView) view);
                return;
            }
        }
        InterfaceC3450b interfaceC3450b = (InterfaceC3450b) view;
        interfaceC3450b.setImageDrawable(null);
        int iIntValue = num != null ? num.intValue() : R.drawable.placeholder_music_default_artwork;
        boolean z11 = false;
        if (enumC3607i0 != null) {
            if (enumC3607i0 == EnumC3607i0.CIRCLE) {
                interfaceC3450b.setCircularImage(true);
                view.setClipToOutline(true);
            } else {
                interfaceC3450b.setCircularImage(false);
            }
        }
        if (collectionItemView != null) {
            iIntValue = interfaceC6171w0.b(collectionItemView);
            if (enumC3607i0 == null) {
                if (EnumC3607i0.e(collectionItemView) == EnumC3607i0.CIRCLE) {
                    interfaceC3450b.setCircularImage(true);
                    view.setClipToOutline(true);
                } else {
                    interfaceC3450b.setCircularImage(false);
                }
            }
        }
        if (collectionItemView instanceof Playlist) {
            Playlist playlist = (Playlist) collectionItemView;
            Map<ArtworkVariantType, String> allArtworkTokens = playlist.getAllArtworkTokens();
            playlist.getTitle();
            playlist.isUserCreatedPlaylist();
            Objects.toString(playlist.getAllArtworkTokens());
            long persistentId = playlist.getPersistentId();
            ArtworkVariantType artworkVariantType3 = artworkVariantType != null ? artworkVariantType : ArtworkVariantType.DEFAULT;
            boolean z12 = false;
            for (ArtworkVariantType artworkVariantType4 : allArtworkTokens.keySet()) {
                String strQ = N.q(persistentId, allArtworkTokens.get(artworkVariantType4), artworkVariantType3);
                Objects.toString(artworkVariantType4);
                if (strQ != null) {
                    z10 = z11;
                    try {
                        String strQ2 = p179i7.j.INSTANCE.q(strQ);
                        if (artworkVariantType4 == ArtworkVariantType.DEFAULT && strQ2 != null) {
                            z12 = true;
                        }
                        Objects.toString(artworkVariantType4);
                    } catch (IOException unused) {
                        playlist.getTitle();
                        Objects.toString(artworkVariantType4);
                    }
                } else {
                    z10 = z11;
                }
                z11 = z10;
            }
            r23 = z11;
            artworkVariantType2 = (!playlist.isUserCreatedPlaylist() || z12) ? artworkVariantType : ArtworkVariantType.PORTRAIT;
        } else {
            r23 = 0;
            artworkVariantType2 = artworkVariantType;
        }
        if (!h(str, collectionItemView) && (collectionItemView != null || strArr2 == null || strArr2.length <= 1)) {
            G.f(interfaceC6171w0, interfaceC3450b, str, collectionItemView, iIntValue, aVar, cVar, artworkVariantType2);
            return;
        }
        int i10 = iIntValue;
        if (strArr2 != null && strArr2.length > 0 && new HashSet(Arrays.asList(strArr2)).size() <= 1 && strArr2.length > 2) {
            strArr2 = new String[]{strArr2[r23]};
        }
        G.e(interfaceC3450b, strArr2, collectionItemView, i10, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void n(final InterfaceC6171w0 interfaceC6171w0, final View view, final String str, String[] strArr, String str2, boolean z10, final p199j7.a aVar, EnumC3607i0 enumC3607i0, Integer num, final int i10, boolean z11) {
        int iIntValue;
        p179i7.k.a(view);
        if (view instanceof CustomImageView) {
            ((CustomImageView) view).k();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            com.bumptech.glide.l lVarC = com.bumptech.glide.c.b(contextA).c(contextA);
            lVarC.getClass();
            lVarC.n(new com.bumptech.glide.l.b(view));
        }
        Object tag = view.getTag(R.id.fetch_artwork_disposable);
        if (tag instanceof Ah.b) {
            ((Ah.b) tag).dispose();
        }
        if (view.getVisibility() == 8) {
            return;
        }
        if (!(view instanceof InterfaceC3450b)) {
            if (str == null || str.isEmpty() || !(view instanceof ImageView)) {
                return;
            }
            com.bumptech.glide.c.e(view).s(str).O((ImageView) view);
            return;
        }
        InterfaceC3450b interfaceC3450b = (InterfaceC3450b) view;
        Mh.l lVarC2 = null;
        interfaceC3450b.setImageDrawable(null);
        if (enumC3607i0 != null) {
            if (enumC3607i0 == EnumC3607i0.CIRCLE) {
                interfaceC3450b.setCircularImage(true);
                view.setClipToOutline(true);
            } else {
                interfaceC3450b.setCircularImage(false);
            }
        }
        if (z11) {
            iIntValue = 0;
        } else {
            iIntValue = num != null ? num.intValue() : interfaceC6171w0.t(i10);
        }
        if (enumC3607i0 == null) {
            if (i10 == 6 || i10 == 11 || i10 == 37 || i10 == 45) {
                interfaceC3450b.setCircularImage(true);
            } else {
                interfaceC3450b.setCircularImage(false);
            }
        }
        if (str != null) {
            G.f(interfaceC6171w0, interfaceC3450b, str, null, iIntValue, aVar == null ? G.b(i10) : aVar, null, ArtworkVariantType.DEFAULT);
            return;
        }
        if (strArr != null) {
            G.e(interfaceC3450b, strArr, null, iIntValue, null);
            return;
        }
        final String[] strArr2 = new String[1];
        if (i10 == 6) {
            try {
                long j10 = Long.parseLong(null);
                Mh.l lVarC3 = G.c(new M6.d(MediaLibrary.e.EntityTypeAlbumArtist, M6.d.b.ID_TYPE_STORE_ID, j10), Long.toString(j10));
                try {
                    strArr2[0] = null;
                } catch (NumberFormatException unused) {
                }
                lVarC2 = lVarC3;
            } catch (NumberFormatException unused2) {
            }
        } else if (str2 != null) {
            lVarC2 = G.c(z10 ? M6.d.b(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), str2) : new M6.d(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), M6.d.b.ID_TYPE_STORE_CLOUD_ID, str2), str2);
            strArr2[0] = str2;
        }
        if (lVarC2 == null) {
            G.f(interfaceC6171w0, interfaceC3450b, str, null, iIntValue, aVar == null ? G.b(i10) : aVar, null, ArtworkVariantType.DEFAULT);
        } else {
            Mh.m mVarI = lVarC2.i(p502yh.a.a());
            final int i11 = iIntValue;
            view.setTag(R.id.fetch_artwork_disposable, mVarI.j(new Dh.e() { // from class: q8.E0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // Dh.e
                public final void accept(Object obj) {
                    Pair pair = (Pair) obj;
                    boolean zEquals = strArr2[0].equals(pair.second);
                    View view2 = view;
                    if (zEquals) {
                        String[] strArr3 = (String[]) pair.first;
                        int length = strArr3.length;
                        int i12 = i11;
                        if (length == 1) {
                            a aVarB = aVar;
                            if (aVarB == null) {
                                aVarB = G.b(i10);
                            }
                            String str3 = ((String[]) pair.first)[0];
                            ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                            InterfaceC6171w0 interfaceC6171w1 = interfaceC6171w0;
                            G.f(interfaceC6171w1, (InterfaceC3450b) view2, str3, null, i12, aVarB, null, artworkVariantType);
                        } else if (strArr3.length > 1) {
                            G.e((InterfaceC3450b) view2, strArr3, null, i12, null);
                        }
                    }
                    view2.setTag(R.id.fetch_artwork_disposable, null);
                }
            }, new Dh.e() { // from class: q8.F0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // Dh.e
                public final void accept(Object obj) {
                    ((Throwable) obj).getMessage();
                    a aVarB = aVar;
                    if (aVarB == null) {
                        aVarB = G.b(i10);
                    }
                    a aVar2 = aVarB;
                    View view2 = view;
                    ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                    int i12 = i11;
                    G.f(interfaceC6171w0, (InterfaceC3450b) view2, str, null, i12, aVar2, null, artworkVariantType);
                    view2.setTag(R.id.fetch_artwork_disposable, null);
                }
            }));
        }
    }

    public static void o(View view, String str) {
        if (str != null) {
            G.f(null, (CustomImageView) view, str, null, 0, null, null, ArtworkVariantType.DEFAULT);
        } else {
            ((CustomImageView) view).setImageDrawable(view.getContext().getDrawable(R.drawable.social_contact_badge_lg));
        }
    }

    public static void p(View view, float f10) {
        if (f10 >= 0.0f) {
            r(view, f10, 0.0f);
        }
    }

    public static void q(View view, float f10) {
        if (f10 >= 0.0f) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) view.getLayoutParams();
            if ((view.getContext() instanceof P0) && ((P0) view.getContext()).useWidescreenLayout()) {
                int i10 = f1.f51264a;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                if (AppleMusicApplication.a.a().getResources().getConfiguration().orientation == 2) {
                    f10 = Math.abs(f1.g().widthPixels - f1.g().heightPixels) / 2.0f;
                }
            }
            int i11 = (int) f10;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = i11;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = i11;
            view.setLayoutParams(bVar);
        }
    }

    public static void r(View view, float f10, float f11) {
        if (!(view.getContext() instanceof P0) || !((P0) view.getContext()).useWidescreenLayout()) {
            int i10 = (int) f11;
            view.setPadding(i10, view.getPaddingTop(), i10, view.getPaddingBottom());
            return;
        }
        int i11 = f1.f51264a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (AppleMusicApplication.a.a().getResources().getConfiguration().orientation == 2) {
            int iAbs = Math.abs(f1.g().widthPixels - f1.g().heightPixels) / 2;
            view.setPadding(iAbs, view.getPaddingTop(), iAbs, view.getPaddingBottom());
        } else {
            int i12 = (int) f10;
            view.setPadding(i12, view.getPaddingTop(), i12, view.getPaddingBottom());
        }
    }

    public static void s(TextView textView, MediaEntity mediaEntity, boolean z10) {
        u(textView, F(mediaEntity, z10));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    public static void t(TextView textView, CollectionItemView collectionItemView) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (collectionItemView != null) {
            boolean zU = o.u(collectionItemView.getContentType());
            boolean zD = L0.d();
            if (!zU || collectionItemView.isDownloaded()) {
                z10 = false;
            } else {
                p144gc.d dVarD = p144gc.d.d();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                dVarD.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AtomicReference<gc.d.c> atomicReference = dVarD.f58714e;
                gc.d.c cVar = atomicReference.get();
                if (cVar == null || jElapsedRealtime - cVar.f58718b >= 1000) {
                    boolean zC = p144gc.d.c(contextA);
                    atomicReference.set(new gc.d.c(jElapsedRealtime, zC));
                    z11 = zC;
                } else {
                    z11 = cVar.f58717a;
                }
                if (z11) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            if ((zU && !zD && collectionItemView.isExplicit()) || z10 || !collectionItemView.isAvailable()) {
                z12 = true;
            }
        }
        u(textView, z12);
    }

    public static void u(TextView textView, boolean z10) {
        ColorStateList textColors = textView.getTextColors();
        int colorForState = textColors.getColorForState(new int[]{-16842910}, textColors.getDefaultColor());
        boolean z11 = colorForState != textColors.getDefaultColor();
        if (z10) {
            if (!z11) {
                colorForState = (textColors.getDefaultColor() & 16777215) | 1275068416;
                textView.setTextColor(colorForState);
                Objects.toString(textView.getText());
                F.g(colorForState);
            } else if (textView.isEnabled()) {
                Objects.toString(textView.getText());
                F.g(colorForState);
                F.g(textColors.getDefaultColor());
                textView.setEnabled(false);
            } else {
                Objects.toString(textView.getText());
                F.g(colorForState);
                F.g(textColors.getDefaultColor());
            }
            if (textView instanceof CustomTextView) {
                CustomTextView customTextView = (CustomTextView) textView;
                Integer explicitBadgeColor = customTextView.getExplicitBadgeColor();
                if (explicitBadgeColor != null && !customTextView.f42248k) {
                    int iE = F.e(0.3f, explicitBadgeColor.intValue());
                    Objects.toString(textView.getText());
                    F.g(iE);
                    customTextView.setExplicitBadgeColor(Integer.valueOf(iE));
                    return;
                }
                if (explicitBadgeColor != null) {
                    Objects.toString(textView.getText());
                    return;
                } else {
                    Objects.toString(textView.getText());
                    customTextView.setExplicitBadgeColor(Integer.valueOf(colorForState));
                    return;
                }
            }
            return;
        }
        if (z11) {
            if (textView.isEnabled()) {
                Objects.toString(textView.getText());
                F.g(colorForState);
                F.g(textColors.getDefaultColor());
            } else {
                Objects.toString(textView.getText());
                F.g(colorForState);
                F.g(textColors.getDefaultColor());
                textView.setEnabled(true);
            }
        } else if (textView.getCurrentTextColor() != textColors.getDefaultColor()) {
            int defaultColor = textColors.getDefaultColor() | (-16777216);
            textView.setTextColor(defaultColor);
            Objects.toString(textView.getText());
            F.g(defaultColor);
        }
        if (textView instanceof CustomTextView) {
            CustomTextView customTextView2 = (CustomTextView) textView;
            Integer explicitBadgeColor2 = customTextView2.getExplicitBadgeColor();
            if (explicitBadgeColor2 != null && customTextView2.f42248k) {
                Objects.toString(textView.getText());
                F.g(explicitBadgeColor2.intValue());
                customTextView2.setExplicitBadgeColor(explicitBadgeColor2);
            } else if (explicitBadgeColor2 != null) {
                Objects.toString(textView.getText());
            } else {
                Objects.toString(textView.getText());
                customTextView2.setExplicitBadgeColor(null);
            }
        }
    }

    public static void v(View view, float f10) {
        if (f10 > 0.0f) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = (int) f10;
            Unit unit = Unit.f62964a;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void w(TextView textView, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            if (collectionItemView.getContentType() == 43) {
                String title = collectionItemView.getTitle();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                if (title.equals(AppleMusicApplication.a.a().getString(R.string.menu_new_playlist))) {
                    textView.setContentDescription(textView.getContext().getString(R.string.accessibility_create_new_playlist_description));
                    return;
                }
            }
            if (!collectionItemView.isExplicit()) {
                textView.setContentDescription(collectionItemView.getTitle());
                return;
            }
            textView.setContentDescription(collectionItemView.getTitle() + textView.getContext().getString(R.string.explicit));
        }
    }

    public static void x(View view) {
        if (f1.j(view.getContext())) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) (f1.g().widthPixels / 3.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    public static void y(View view, float f10) {
        if (f10 != 0.0f) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMarginEnd(Math.round(f10));
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void z(View view, float f10) {
        if (f10 != 0.0f) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMarginStart(Math.round(f10));
            view.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements R0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f69972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AbstractC2935h.b f69973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T.d f69974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Z6.a f69975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ g f69976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f69977f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ C2934g f69978g;

        public a(f fVar, AbstractC2935h.b bVar, T.d dVar, Z6.a aVar, g gVar, int i10, C2934g c2934g) {
            this.f69972a = fVar;
            this.f69973b = bVar;
            this.f69974c = dVar;
            this.f69975d = aVar;
            this.f69976e = gVar;
            this.f69977f = i10;
            this.f69978g = c2934g;
        }

        @Override // com.apple.android.music.common.R0.a
        public final PlayerMainFragment.l c() {
            return null;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.apple.android.music.common.R0.a
        public final void k(int i10, CollectionItemView collectionItemView) {
            f fVar = this.f69972a;
            int itemPosition = fVar.getItemPosition(collectionItemView);
            if (itemPosition != -1) {
                fVar.removeItemAt(itemPosition);
                if (collectionItemView instanceof SocialProfile) {
                    AbstractC2935h dataSource = this.f69973b.a();
                    kotlin.jvm.internal.l.g(dataSource, "dataSource");
                    T.d dVar = this.f69974c;
                    C1708k0 c1708k0 = C1708k0.f13636a;
                    Xj.c cVar = Y.f13596a;
                    Xj.b bVar = Xj.b.f26480b;
                    C2947u c2947u = new C2947u(bVar, dataSource);
                    c2947u.a(dVar.f32614a);
                    int i11 = T.f32604k;
                    this.f69975d.f20916d.d(T.c.a(q.f22955a.z0(), bVar, c1708k0, null, dVar, null, c2947u, null));
                }
            }
            if (fVar.getItemCount() == 0 && (fVar instanceof PageModule)) {
                ((p119f8.a) this.f69976e).k(this.f69977f, (PageModule) fVar);
            } else {
                this.f69978g.f().c();
            }
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean r() {
            return false;
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean v() {
            return false;
        }

        @Override // com.apple.android.music.common.R0.a
        public final void o(int i10, CollectionItemView collectionItemView) {
        }
    }
}
