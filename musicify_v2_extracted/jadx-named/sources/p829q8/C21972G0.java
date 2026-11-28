package p829q8;

import ad.C8488h;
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
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.paging.AbstractC9299T;
import androidx.paging.AbstractC9320h;
import androidx.paging.C9318g;
import androidx.paging.C9342u;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.Carousel;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.browse.C10644h;
import com.apple.android.music.common.C11502G;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.InterfaceC11560P0;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.InterfaceC11819b;
import com.apple.android.music.common.SnappyGridLayoutManager;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.shows.C15115e;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.EnumC15503K;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.ComponentCallbacks2C16278l;
import com.google.android.exoplayer2.C16311C;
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
import kotlin.jvm.internal.C19981l;
import lc.C20313a;
import lc.C20314b;
import lc.C20315c;
import lc.C20316d;
import lc.C20317e;
import lc.C20318f;
import lc.C20319g;
import lc.C20320h;
import lc.C20321i;
import lc.C20322j;
import lc.C20323k;
import lc.C20324l;
import lc.C20325m;
import lc.C20326n;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p118F9.C1369o;
import p150H.C1787a;
import p259M6.C3651d;
import p270Mh.C3758l;
import p270Mh.C3759m;
import p292Nj.C4087Y;
import p292Nj.C4110k0;
import p363R6.C5033b;
import p369Rc.C5111z;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p524Z6.AbstractC8234a;
import p524Z6.C8238e;
import p524Z6.C8240g;
import p524Z6.InterfaceC8239f;
import p525Z7.C8247f;
import p525Z7.C8249h;
import p637f8.C18415a;
import p637f8.C18418d;
import p637f8.InterfaceC18421g;
import p658gc.C18715d;
import p689i7.EnumC19125j;
import p689i7.ViewTreeObserverOnPreDrawListenerC19126k;
import p709j7.EnumC19326a;
import p712ja.C19388L0;
import p979yh.C25431a;

/* JADX INFO: renamed from: q8.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C21972G0 {

    /* JADX INFO: renamed from: a */
    public static final DateFormat f71679a = DateFormat.getDateInstance(1, Resources.getSystem().getConfiguration().locale);

    /* JADX INFO: renamed from: q8.G0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f71687a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            f71687a = iArr;
            try {
                iArr[SocialProfileStatus.PROFILE_SELF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71687a[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71687a[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71687a[SocialProfileStatus.PROFILE_BLOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71687a[SocialProfileStatus.PROFILE_NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: q8.G0$c */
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

    /* JADX INFO: renamed from: A */
    public static void m28603A(View view, float f10, float f11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (f10 == marginLayoutParams.topMargin && f11 == marginLayoutParams.bottomMargin) {
            return;
        }
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, Math.round(f10), marginLayoutParams.rightMargin, Math.round(f11));
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: B */
    public static void m28604B(View view, float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), f10 != 0.0f ? Math.round(f10) : view.getPaddingTop(), view.getPaddingRight(), f11 != 0.0f ? Math.round(f11) : view.getPaddingBottom());
    }

    /* JADX INFO: renamed from: C */
    public static void m28605C(CustomTextView customTextView, CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: D */
    public static void m28606D(TextView textView, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            textView.setGravity(EnumC12444i0.m16368e(collectionItemView) == EnumC12444i0.CIRCLE ? 1 : 8388611);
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
    /* JADX INFO: renamed from: E */
    public static void m28607E(InterfaceC22696w0 interfaceC22696w0, RecyclerView recyclerView, InterfaceC8239f interfaceC8239f, InterfaceC18421g interfaceC18421g, RecyclerView.C9419t c9419t, int i10, int i11) {
        C12175x c20320h;
        int kind;
        boolean zIsCompact;
        HashMap mapM16913a;
        String str;
        RecyclerView.AbstractC9413n carouselConfiguringLayoutManager;
        float f10;
        int dimensionPixelSize;
        int i12;
        RecyclerView.AbstractC9413n carouselConfiguringLayoutManager2;
        boolean zMo15251w;
        int iMo15249g;
        AbstractC8234a c8238e;
        AbstractC9320h.b c8247f;
        AbstractC8234a abstractC8234a;
        Context context;
        InterfaceC11571R0 interfaceC11571R0;
        InterfaceC11571R0 interfaceC11571R0Mo15248f;
        ViewDataBinding viewDataBindingM11715d;
        int i13;
        int i14;
        CarouselConfiguringLayoutManager carouselConfiguringLayoutManager3;
        int dimensionPixelSize2;
        int i15;
        if (interfaceC8239f == null) {
            return;
        }
        recyclerView.setRecycledViewPool(c9419t);
        if (i10 == 1) {
            c20320h = new C20320h();
        } else if (i10 == 300) {
            c20320h = new C20315c();
        } else if (i10 == 5 || i10 == 6) {
            c20320h = new C20320h();
        } else if (i10 == 7) {
            c20320h = new C20317e();
        } else if (i10 == 14) {
            c20320h = new C20314b();
        } else if (i10 == 15) {
            c20320h = new C20318f();
        } else if (i10 == 201) {
            c20320h = new C20320h();
        } else if (i10 != 202) {
            switch (i10) {
                case 9:
                    c20320h = new C20314b();
                    break;
                case 10:
                    c20320h = new C20321i();
                    break;
                case 11:
                    c20320h = new C20326n();
                    break;
                case 12:
                    c20320h = new C20313a();
                    break;
                default:
                    switch (i10) {
                        case 18:
                            c20320h = new C12175x(R.layout.feature_b_vertical);
                            break;
                        case 19:
                            c20320h = new C12175x(R.layout.social_swiping_grid_item);
                            break;
                        case 20:
                        case 28:
                            c20320h = new C20320h();
                            break;
                        case 21:
                            C20316d c20316d = new C20316d();
                            c20316d.f65975c = new C20317e();
                            c20320h = c20316d;
                            break;
                        case 22:
                            c20320h = new C20325m();
                            break;
                        case 23:
                            c20320h = new C20322j();
                            break;
                        case 24:
                            c20320h = new C20324l();
                            break;
                        case 25:
                            c20320h = new C20323k();
                            break;
                        case 26:
                            c20320h = new C12175x(R.layout.stacked_grid_f_video);
                            break;
                        case 27:
                            c20320h = new C20319g();
                            break;
                        default:
                            switch (i10) {
                                case C13449BR.showcaseTimeCaption /* 397 */:
                                case C13449BR.shuffleActionAllowed /* 398 */:
                                case C13449BR.sideImage /* 399 */:
                                    c20320h = new C15115e(false);
                                    break;
                                case C13449BR.sidePadding /* 400 */:
                                    c20320h = new C20321i();
                                    break;
                                case 401:
                                    C20321i c20321i = new C20321i();
                                    c20321i.f65976c = 2;
                                    c20320h = c20321i;
                                    break;
                                default:
                                    c20320h = null;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            c20320h = new C10644h(1);
        }
        boolean z10 = interfaceC8239f instanceof PageModule;
        if (z10) {
            PageModule pageModule = (PageModule) interfaceC8239f;
            zIsCompact = pageModule.isCompact();
            kind = pageModule.getKind();
            String recoId = pageModule.getRecoId();
            mapM16913a = EnumC13331b.m16913a(pageModule, i11, null, null, null, null);
            str = recoId;
        } else {
            kind = 315;
            zIsCompact = false;
            mapM16913a = null;
            str = null;
        }
        interfaceC22696w0.getClass();
        C5033b c5033b = C22245W2.f73124a;
        C15566i1.f52682b.getClass();
        EnumC15503K enumC15503KM19456x = C15566i1.m19456x();
        if (enumC15503KM19456x == EnumC15503K.FOLDABLE) {
            Integer numM19457y = C15566i1.m19457y();
            enumC15503KM19456x = numM19457y != null ? numM19457y.intValue() >= 600 ? EnumC15503K.TABLET : EnumC15503K.PHONE : null;
        }
        if (enumC15503KM19456x == EnumC15503K.TABLET) {
            int integer = recyclerView.getContext().getResources().getInteger(R.integer.grid_b_column_count);
            recyclerView.getContext().getResources().getInteger(R.integer.grid_c_column_count);
            int integer2 = recyclerView.getContext().getResources().getInteger(R.integer.grid_b_span_count);
            int contentType = interfaceC8239f.getItemCount() > 0 ? interfaceC8239f.getItemAtIndex(0).getContentType() : 0;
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
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            int integer3 = AppleMusicApplication.C10541a.m15193a().getResources().getInteger(R.integer.grid_a_column_count);
            int integer4 = AppleMusicApplication.C10541a.m15193a().getResources().getInteger(R.integer.grid_b_column_count);
            int integer5 = AppleMusicApplication.C10541a.m15193a().getResources().getInteger(R.integer.grid_c_column_count);
            if (i10 == 5) {
                integer3 = integer5;
            } else if (i10 != 12) {
                integer3 = integer4;
            }
            if (i10 == 1) {
                carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer3 / i14, recyclerView.getContext());
            } else if (i10 != 18) {
                if (i10 == 6) {
                    carouselConfiguringLayoutManager3 = new CarouselConfiguringLayoutManager(recyclerView.getContext(), integer3 / i14, -1, 0, -1, 0, -1, null, c5033b);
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
                                if (C15557f1.m19406j(context4)) {
                                    dimensionPixelSize4 /= 2;
                                    dimensionPixelSize2 = context4.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
                                } else {
                                    dimensionPixelSize2 = dimensionPixelSize4 / 2;
                                }
                                i15 = dimensionPixelSize2 + dimensionPixelSize4;
                            }
                            carouselConfiguringLayoutManager3 = new CarouselConfiguringLayoutManager(context2, f11, dimensionPixelSize3, 0, -1, 0, -1, Integer.valueOf(i15), c5033b);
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
                                        case C13449BR.showcaseTimeCaption /* 397 */:
                                        case C13449BR.shuffleActionAllowed /* 398 */:
                                            recyclerView.getContext();
                                            carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                                            break;
                                        case C13449BR.sideImage /* 399 */:
                                        case 401:
                                            carouselConfiguringLayoutManager = new CarouselConfiguringLayoutManager(integer / 2.0f, recyclerView.getContext());
                                            break;
                                        case C13449BR.sidePadding /* 400 */:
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
            if ((carouselConfiguringLayoutManager2 instanceof SnappyGridLayoutManager) || interfaceC8239f.getItemCount() <= 0) {
                zMo15251w = false;
            } else {
                boolean zMo28834n = interfaceC22696w0.mo28834n(interfaceC8239f);
                int i16 = C15557f1.m19403g().widthPixels;
                int i17 = SnappyGridLayoutManager.f41840Y;
                float f12 = 0;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) ((f12 / f12) - f12), C16311C.BUFFER_FLAG_ENCRYPTED);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(1073741823, 0);
                if (zMo28834n && (interfaceC8239f instanceof ItemWrapper)) {
                    ItemWrapper itemWrapper = (ItemWrapper) interfaceC8239f;
                    if (itemWrapper.getSourceItem() instanceof PageModule) {
                        ((PageModule) itemWrapper.getSourceItem()).setTrackChartViewItemCount(4);
                    }
                }
                if (zMo28834n) {
                    int iMo5656a = c20320h.mo5656a(interfaceC8239f.getGroupedCollectionItemAtIndex(0).get(0));
                    viewDataBindingM11715d = iMo5656a != 0 ? C8878g.m11715d(LayoutInflater.from(recyclerView.getContext()), iMo5656a, new FrameLayout(recyclerView.getContext()), true, interfaceC22696w0) : null;
                    viewDataBindingM11715d.mo11688j0(45, interfaceC22696w0);
                    viewDataBindingM11715d.mo11688j0(85, interfaceC8239f.getGroupedCollectionItemAtIndex(0));
                } else {
                    CollectionItemView itemAtIndex = interfaceC8239f.getItemAtIndex(0);
                    int iMo5656a2 = c20320h.mo5656a(itemAtIndex);
                    viewDataBindingM11715d = iMo5656a2 != 0 ? C8878g.m11715d(LayoutInflater.from(recyclerView.getContext()), iMo5656a2, new FrameLayout(recyclerView.getContext()), true, interfaceC22696w0) : null;
                    viewDataBindingM11715d.mo11688j0(92, itemAtIndex);
                    if (itemAtIndex instanceof PageModule) {
                        kind = itemAtIndex.getKind();
                    }
                }
                viewDataBindingM11715d.m11694n();
                View view = viewDataBindingM11715d.f31017d;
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
                zMo15251w = false;
                recyclerView.getLayoutParams().height = Math.max(0, view.getMeasuredHeight());
            }
            int i21 = kind;
            AbstractC9299T.d.a aVar = new AbstractC9299T.d.a();
            aVar.f33117d = zMo15251w;
            aVar.m13179b(5);
            AbstractC9299T.d dVarM13178a = aVar.m13178a();
            iMo15249g = interfaceC22696w0.mo15249g();
            if (z10) {
                zMo15251w = interfaceC22696w0.mo15251w((PageModule) interfaceC8239f);
            }
            if (interfaceC22696w0.mo28834n(interfaceC8239f)) {
                c8238e = new C8240g(recyclerView.getContext(), c20320h, C18418d.f59550a);
                if (!zMo15251w) {
                    iMo15249g = Log.LOG_LEVEL_OFF;
                }
                C8249h c8249h = new C8249h();
                c8249h.f28649a = interfaceC8239f;
                c8249h.f28650b = iMo15249g;
                c8247f = c8249h;
            } else {
                c8238e = new C8238e(recyclerView.getContext(), c20320h);
                c8247f = new C8247f(interfaceC8239f, zMo15251w, iMo15249g);
            }
            AbstractC9320h.b bVar = c8247f;
            abstractC8234a = c8238e;
            AbstractC9320h dataSource = bVar.mo10791a();
            C19981l.m26525g(dataSource, "dataSource");
            C4110k0 c4110k0 = C4110k0.f13810a;
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            C9342u c9342u = new C9342u(executorC7857b, dataSource);
            c9342u.mo8640a(dVarM13178a.f33110a);
            int i22 = AbstractC9299T.f33100k;
            C9318g c9318gM13177a = AbstractC9299T.c.m13177a(C6890q.f23247a.mo6852z0(), executorC7857b, c4110k0, null, dVarM13178a, null, c9342u, null);
            abstractC8234a.f21180d.m13191d(c9318gM13177a);
            C11931r c11931r = (C11931r) interfaceC22696w0.mo15248f(recyclerView.getContext(), interfaceC8239f);
            c11931r.mo15843l(new a(interfaceC8239f, bVar, dVarM13178a, abstractC8234a, interfaceC18421g, i11, c9318gM13177a));
            c11931r.mo2728i0(interfaceC8239f);
            abstractC8234a.f28590g = c11931r;
            abstractC8234a.f28595l = c11931r;
            context = recyclerView.getContext();
            abstractC8234a.f28591h = interfaceC22696w0;
            if (abstractC8234a.f28590g == null) {
                interfaceC11571R0Mo15248f = interfaceC22696w0.mo15248f(context, interfaceC8239f);
                abstractC8234a.f28590g = interfaceC11571R0Mo15248f;
                if (interfaceC11571R0Mo15248f == null) {
                    abstractC8234a.f28590g = new C11931r(context, interfaceC8239f);
                }
            }
            abstractC8234a.f28592i = i21;
            abstractC8234a.f28594k = str;
            interfaceC11571R0 = abstractC8234a.f28590g;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo15845p(mapM16913a);
            }
            if ((carouselConfiguringLayoutManager2 instanceof CarouselConfiguringLayoutManager) || !(recyclerView instanceof AbsolutePeekCarousel)) {
                recyclerView.setLayoutManager(carouselConfiguringLayoutManager2);
                if (i10 == 18) {
                    recyclerView.getRecycledViewPool().mo13608a();
                }
            } else {
                AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) recyclerView;
                CarouselConfiguringLayoutManager carouselConfiguringLayoutManager4 = (CarouselConfiguringLayoutManager) carouselConfiguringLayoutManager2;
                absolutePeekCarousel.setNumViewsToShowOnScreen(carouselConfiguringLayoutManager4.f42907M);
                Integer num = carouselConfiguringLayoutManager4.f42913X;
                if (num != null) {
                    absolutePeekCarousel.setPeek(num.intValue());
                }
                absolutePeekCarousel.setPadding(new Carousel.C10380b(carouselConfiguringLayoutManager4.f42908Q, carouselConfiguringLayoutManager4.f42909T, carouselConfiguringLayoutManager4.f42910U, carouselConfiguringLayoutManager4.f42911V, carouselConfiguringLayoutManager4.f42912W));
            }
            recyclerView.setAdapter(abstractC8234a);
        }
        boolean z11 = interfaceC8239f.getItemCount() <= 0 || EnumC12444i0.m16368e(interfaceC8239f.getItemAtIndex(0)) == EnumC12444i0.SQUARE;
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
                        if (C15557f1.m19406j(context8)) {
                            dimensionPixelSize6 /= 2;
                            dimensionPixelSize = context8.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
                        } else {
                            dimensionPixelSize = dimensionPixelSize6 / 2;
                        }
                        i12 = dimensionPixelSize + dimensionPixelSize6;
                    }
                    Integer numValueOf = Integer.valueOf(i12);
                    C19981l.m26525g(context6, "context");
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
                                case C13449BR.showcaseTimeCaption /* 397 */:
                                case C13449BR.shuffleActionAllowed /* 398 */:
                                    recyclerView.getContext();
                                    carouselConfiguringLayoutManager = new LinearLayoutManager(1);
                                    break;
                                case C13449BR.sideImage /* 399 */:
                                case 401:
                                    break;
                                case C13449BR.sidePadding /* 400 */:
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
            zMo15251w = false;
        } else {
            zMo15251w = false;
        }
        int i23 = kind;
        AbstractC9299T.d.a aVar2 = new AbstractC9299T.d.a();
        aVar2.f33117d = zMo15251w;
        aVar2.m13179b(5);
        AbstractC9299T.d dVarM13178a2 = aVar2.m13178a();
        iMo15249g = interfaceC22696w0.mo15249g();
        if (z10) {
            zMo15251w = interfaceC22696w0.mo15251w((PageModule) interfaceC8239f);
        }
        if (interfaceC22696w0.mo28834n(interfaceC8239f)) {
            c8238e = new C8240g(recyclerView.getContext(), c20320h, C18418d.f59550a);
            if (!zMo15251w) {
                iMo15249g = Log.LOG_LEVEL_OFF;
            }
            C8249h c8249h2 = new C8249h();
            c8249h2.f28649a = interfaceC8239f;
            c8249h2.f28650b = iMo15249g;
            c8247f = c8249h2;
        } else {
            c8238e = new C8238e(recyclerView.getContext(), c20320h);
            c8247f = new C8247f(interfaceC8239f, zMo15251w, iMo15249g);
        }
        AbstractC9320h.b bVar2 = c8247f;
        abstractC8234a = c8238e;
        AbstractC9320h dataSource2 = bVar2.mo10791a();
        C19981l.m26525g(dataSource2, "dataSource");
        C4110k0 c4110k1 = C4110k0.f13810a;
        C7858c c7858c2 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
        C9342u c9342u2 = new C9342u(executorC7857b2, dataSource2);
        c9342u2.mo8640a(dVarM13178a2.f33110a);
        int i24 = AbstractC9299T.f33100k;
        C9318g c9318gM13177a2 = AbstractC9299T.c.m13177a(C6890q.f23247a.mo6852z0(), executorC7857b2, c4110k1, null, dVarM13178a2, null, c9342u2, null);
        abstractC8234a.f21180d.m13191d(c9318gM13177a2);
        C11931r c11931r2 = (C11931r) interfaceC22696w0.mo15248f(recyclerView.getContext(), interfaceC8239f);
        c11931r2.mo15843l(new a(interfaceC8239f, bVar2, dVarM13178a2, abstractC8234a, interfaceC18421g, i11, c9318gM13177a2));
        c11931r2.mo2728i0(interfaceC8239f);
        abstractC8234a.f28590g = c11931r2;
        abstractC8234a.f28595l = c11931r2;
        context = recyclerView.getContext();
        abstractC8234a.f28591h = interfaceC22696w0;
        if (abstractC8234a.f28590g == null) {
            interfaceC11571R0Mo15248f = interfaceC22696w0.mo15248f(context, interfaceC8239f);
            abstractC8234a.f28590g = interfaceC11571R0Mo15248f;
            if (interfaceC11571R0Mo15248f == null) {
                abstractC8234a.f28590g = new C11931r(context, interfaceC8239f);
            }
        }
        abstractC8234a.f28592i = i23;
        abstractC8234a.f28594k = str;
        interfaceC11571R0 = abstractC8234a.f28590g;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo15845p(mapM16913a);
        }
        if (carouselConfiguringLayoutManager2 instanceof CarouselConfiguringLayoutManager) {
            recyclerView.setLayoutManager(carouselConfiguringLayoutManager2);
            if (i10 == 18) {
                recyclerView.getRecycledViewPool().mo13608a();
            }
        } else {
            recyclerView.setLayoutManager(carouselConfiguringLayoutManager2);
            if (i10 == 18) {
                recyclerView.getRecycledViewPool().mo13608a();
            }
        }
        recyclerView.setAdapter(abstractC8234a);
    }

    /* JADX INFO: renamed from: F */
    public static boolean m28608F(MediaEntity mediaEntity, boolean z10) {
        if (mediaEntity == null) {
            return false;
        }
        boolean zM2324u = C1369o.m2324u(mediaEntity.getContentType());
        return (zM2324u && !C19388L0.m25697d() && mediaEntity.isExplicit()) || (zM2324u && z10 && !(mediaEntity.getLibraryAttributes() != null && mediaEntity.getLibraryAttributes().getIsDownloaded())) || !mediaEntity.isAvailable();
    }

    /* JADX INFO: renamed from: G */
    public static boolean m28609G(CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: a */
    public static void m28610a(View view, String str) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C8835b) {
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) layoutParams;
            c8835b.f30645G = str;
            view.setLayoutParams(c8835b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m28611b(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PageModule) {
            PageModule pageModule = (PageModule) collectionItemView;
            if (pageModule.getSeparatorOverride() != null && (pageModule.getSeparatorOverride().equals(PageModule.SeparatorOverride.HIDDEN) || pageModule.getSeparatorOverride().equals(PageModule.SeparatorOverride.HIDE))) {
                return 4;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static float m28612c(float f10, Context context) {
        return context.getResources().getDimension(R.dimen.endMargin) - f10;
    }

    /* JADX INFO: renamed from: d */
    public static int m28613d(SocialProfileStatus socialProfileStatus) {
        int i10 = b.f71687a[socialProfileStatus.ordinal()];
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

    /* JADX INFO: renamed from: e */
    public static int m28614e(CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: f */
    public static String m28615f(Context context, int i10, SocialProfileStatus socialProfileStatus, int i11, String str) {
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
            return context.getString(m28613d(socialProfileStatus));
        }
        if (i11 != 1) {
            return null;
        }
        return socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED ? context.getString(R.string.social_profile_state_follow_requested) : context.getString(R.string.social_profile_state_following);
    }

    /* JADX INFO: renamed from: g */
    public static String m28616g(Context context, CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: h */
    public static boolean m28617h(String str, CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: i */
    public static boolean m28618i() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return bagConfigM3016b == null || bagConfigM3016b.isInvoiceSettingsEnabled();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m28619j(CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: k */
    public static void m28620k(View view, String str) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.button_label);
            textView.setText(str);
            Locale.getDefault().getLanguage();
            textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC21989H0(textView, str));
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m28621l(CollectionItemView collectionItemView) {
        collectionItemView.getContentType();
        return ((collectionItemView instanceof PageModule) && ((PageModule) collectionItemView).getTag() != null) || collectionItemView.getTitle() == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX INFO: renamed from: m */
    public static void m28622m(InterfaceC22696w0 interfaceC22696w0, View view, String str, CollectionItemView collectionItemView, EnumC19326a enumC19326a, EnumC12444i0 enumC12444i0, String[] strArr, Integer num, c cVar, float f10, ArtworkVariantType artworkVariantType) {
        ?? r23;
        ArtworkVariantType artworkVariantType2;
        boolean z10;
        String[] strArr2 = strArr;
        interfaceC22696w0.getClass();
        ViewTreeObserverOnPreDrawListenerC19126k.m25370a(view);
        if (view instanceof CustomImageView) {
            ((CustomImageView) view).m15765k();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            ComponentCallbacks2C16278l componentCallbacks2C16278lM10258c = ComponentCallbacks2C16267c.m20092b(contextM15193a).m10258c(contextM15193a);
            componentCallbacks2C16278lM10258c.getClass();
            componentCallbacks2C16278lM10258c.m20112n(new ComponentCallbacks2C16278l.b(view));
        }
        if (view.getVisibility() == 8) {
            return;
        }
        if (!(view instanceof InterfaceC11819b)) {
            if (str == null || str.isEmpty() || !(view instanceof ImageView)) {
                return;
            }
            if (f10 > 0.0f) {
                ComponentCallbacks2C16267c.m20095e(view).mo9597s(str).mo9562a(new C8488h().m10977E(new C5111z(Math.round(f10)), true)).m20109O((ImageView) view);
                return;
            } else {
                ComponentCallbacks2C16267c.m20095e(view).mo9597s(str).m20109O((ImageView) view);
                return;
            }
        }
        InterfaceC11819b interfaceC11819b = (InterfaceC11819b) view;
        interfaceC11819b.setImageDrawable(null);
        int iIntValue = num != null ? num.intValue() : R.drawable.placeholder_music_default_artwork;
        boolean z11 = false;
        if (enumC12444i0 != null) {
            if (enumC12444i0 == EnumC12444i0.CIRCLE) {
                interfaceC11819b.setCircularImage(true);
                view.setClipToOutline(true);
            } else {
                interfaceC11819b.setCircularImage(false);
            }
        }
        if (collectionItemView != null) {
            iIntValue = interfaceC22696w0.mo16509b(collectionItemView);
            if (enumC12444i0 == null) {
                if (EnumC12444i0.m16368e(collectionItemView) == EnumC12444i0.CIRCLE) {
                    interfaceC11819b.setCircularImage(true);
                    view.setClipToOutline(true);
                } else {
                    interfaceC11819b.setCircularImage(false);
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
                String strM15823q = EnumC11551N.m15823q(persistentId, allArtworkTokens.get(artworkVariantType4), artworkVariantType3);
                Objects.toString(artworkVariantType4);
                if (strM15823q != null) {
                    z10 = z11;
                    try {
                        String strM25363q = EnumC19125j.INSTANCE.m25363q(strM15823q);
                        if (artworkVariantType4 == ArtworkVariantType.DEFAULT && strM25363q != null) {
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
        if (!m28617h(str, collectionItemView) && (collectionItemView != null || strArr2 == null || strArr2.length <= 1)) {
            C11502G.m15780f(interfaceC22696w0, interfaceC11819b, str, collectionItemView, iIntValue, enumC19326a, cVar, artworkVariantType2);
            return;
        }
        int i10 = iIntValue;
        if (strArr2 != null && strArr2.length > 0 && new HashSet(Arrays.asList(strArr2)).size() <= 1 && strArr2.length > 2) {
            strArr2 = new String[]{strArr2[r23]};
        }
        C11502G.m15779e(interfaceC11819b, strArr2, collectionItemView, i10, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static void m28623n(final InterfaceC22696w0 interfaceC22696w0, final View view, final String str, String[] strArr, String str2, boolean z10, final EnumC19326a enumC19326a, EnumC12444i0 enumC12444i0, Integer num, final int i10, boolean z11) {
        int iIntValue;
        ViewTreeObserverOnPreDrawListenerC19126k.m25370a(view);
        if (view instanceof CustomImageView) {
            ((CustomImageView) view).m15765k();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            ComponentCallbacks2C16278l componentCallbacks2C16278lM10258c = ComponentCallbacks2C16267c.m20092b(contextM15193a).m10258c(contextM15193a);
            componentCallbacks2C16278lM10258c.getClass();
            componentCallbacks2C16278lM10258c.m20112n(new ComponentCallbacks2C16278l.b(view));
        }
        Object tag = view.getTag(R.id.fetch_artwork_disposable);
        if (tag instanceof InterfaceC0136b) {
            ((InterfaceC0136b) tag).dispose();
        }
        if (view.getVisibility() == 8) {
            return;
        }
        if (!(view instanceof InterfaceC11819b)) {
            if (str == null || str.isEmpty() || !(view instanceof ImageView)) {
                return;
            }
            ComponentCallbacks2C16267c.m20095e(view).mo9597s(str).m20109O((ImageView) view);
            return;
        }
        InterfaceC11819b interfaceC11819b = (InterfaceC11819b) view;
        C3758l c3758lM15777c = null;
        interfaceC11819b.setImageDrawable(null);
        if (enumC12444i0 != null) {
            if (enumC12444i0 == EnumC12444i0.CIRCLE) {
                interfaceC11819b.setCircularImage(true);
                view.setClipToOutline(true);
            } else {
                interfaceC11819b.setCircularImage(false);
            }
        }
        if (z11) {
            iIntValue = 0;
        } else {
            iIntValue = num != null ? num.intValue() : interfaceC22696w0.mo28835t(i10);
        }
        if (enumC12444i0 == null) {
            if (i10 == 6 || i10 == 11 || i10 == 37 || i10 == 45) {
                interfaceC11819b.setCircularImage(true);
            } else {
                interfaceC11819b.setCircularImage(false);
            }
        }
        if (str != null) {
            C11502G.m15780f(interfaceC22696w0, interfaceC11819b, str, null, iIntValue, enumC19326a == null ? C11502G.m15776b(i10) : enumC19326a, null, ArtworkVariantType.DEFAULT);
            return;
        }
        if (strArr != null) {
            C11502G.m15779e(interfaceC11819b, strArr, null, iIntValue, null);
            return;
        }
        final String[] strArr2 = new String[1];
        if (i10 == 6) {
            try {
                long j10 = Long.parseLong(null);
                C3758l c3758lM15777c2 = C11502G.m15777c(new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbumArtist, C3651d.b.ID_TYPE_STORE_ID, j10), Long.toString(j10));
                try {
                    strArr2[0] = null;
                } catch (NumberFormatException unused) {
                }
                c3758lM15777c = c3758lM15777c2;
            } catch (NumberFormatException unused2) {
            }
        } else if (str2 != null) {
            c3758lM15777c = C11502G.m15777c(z10 ? C3651d.m5647b(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), str2) : new C3651d(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), C3651d.b.ID_TYPE_STORE_CLOUD_ID, str2), str2);
            strArr2[0] = str2;
        }
        if (c3758lM15777c == null) {
            C11502G.m15780f(interfaceC22696w0, interfaceC11819b, str, null, iIntValue, enumC19326a == null ? C11502G.m15776b(i10) : enumC19326a, null, ArtworkVariantType.DEFAULT);
        } else {
            C3759m c3759mM32294i = c3758lM15777c.m32294i(C25431a.m31570a());
            final int i11 = iIntValue;
            view.setTag(R.id.fetch_artwork_disposable, c3759mM32294i.m32295j(new InterfaceC0873e() { // from class: q8.E0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    Pair pair = (Pair) obj;
                    boolean zEquals = strArr2[0].equals(pair.second);
                    View view2 = view;
                    if (zEquals) {
                        String[] strArr3 = (String[]) pair.first;
                        int length = strArr3.length;
                        int i12 = i11;
                        if (length == 1) {
                            EnumC19326a enumC19326aM15776b = enumC19326a;
                            if (enumC19326aM15776b == null) {
                                enumC19326aM15776b = C11502G.m15776b(i10);
                            }
                            String str3 = ((String[]) pair.first)[0];
                            ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                            InterfaceC22696w0 interfaceC22696w1 = interfaceC22696w0;
                            C11502G.m15780f(interfaceC22696w1, (InterfaceC11819b) view2, str3, null, i12, enumC19326aM15776b, null, artworkVariantType);
                        } else if (strArr3.length > 1) {
                            C11502G.m15779e((InterfaceC11819b) view2, strArr3, null, i12, null);
                        }
                    }
                    view2.setTag(R.id.fetch_artwork_disposable, null);
                }
            }, new InterfaceC0873e() { // from class: q8.F0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    ((Throwable) obj).getMessage();
                    EnumC19326a enumC19326aM15776b = enumC19326a;
                    if (enumC19326aM15776b == null) {
                        enumC19326aM15776b = C11502G.m15776b(i10);
                    }
                    EnumC19326a enumC19326a2 = enumC19326aM15776b;
                    View view2 = view;
                    ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                    int i12 = i11;
                    C11502G.m15780f(interfaceC22696w0, (InterfaceC11819b) view2, str, null, i12, enumC19326a2, null, artworkVariantType);
                    view2.setTag(R.id.fetch_artwork_disposable, null);
                }
            }));
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m28624o(View view, String str) {
        if (str != null) {
            C11502G.m15780f(null, (CustomImageView) view, str, null, 0, null, null, ArtworkVariantType.DEFAULT);
        } else {
            ((CustomImageView) view).setImageDrawable(view.getContext().getDrawable(R.drawable.social_contact_badge_lg));
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m28625p(View view, float f10) {
        if (f10 >= 0.0f) {
            m28627r(view, f10, 0.0f);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m28626q(View view, float f10) {
        if (f10 >= 0.0f) {
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) view.getLayoutParams();
            if ((view.getContext() instanceof InterfaceC11560P0) && ((InterfaceC11560P0) view.getContext()).useWidescreenLayout()) {
                int i10 = C15557f1.f52645a;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().orientation == 2) {
                    f10 = Math.abs(C15557f1.m19403g().widthPixels - C15557f1.m19403g().heightPixels) / 2.0f;
                }
            }
            int i11 = (int) f10;
            ((ViewGroup.MarginLayoutParams) c8835b).leftMargin = i11;
            ((ViewGroup.MarginLayoutParams) c8835b).rightMargin = i11;
            view.setLayoutParams(c8835b);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m28627r(View view, float f10, float f11) {
        if (!(view.getContext() instanceof InterfaceC11560P0) || !((InterfaceC11560P0) view.getContext()).useWidescreenLayout()) {
            int i10 = (int) f11;
            view.setPadding(i10, view.getPaddingTop(), i10, view.getPaddingBottom());
            return;
        }
        int i11 = C15557f1.f52645a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().orientation == 2) {
            int iAbs = Math.abs(C15557f1.m19403g().widthPixels - C15557f1.m19403g().heightPixels) / 2;
            view.setPadding(iAbs, view.getPaddingTop(), iAbs, view.getPaddingBottom());
        } else {
            int i12 = (int) f10;
            view.setPadding(i12, view.getPaddingTop(), i12, view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m28628s(TextView textView, MediaEntity mediaEntity, boolean z10) {
        m28630u(textView, m28608F(mediaEntity, z10));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX INFO: renamed from: t */
    public static void m28629t(TextView textView, CollectionItemView collectionItemView) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (collectionItemView != null) {
            boolean zM2324u = C1369o.m2324u(collectionItemView.getContentType());
            boolean zM25697d = C19388L0.m25697d();
            if (!zM2324u || collectionItemView.isDownloaded()) {
                z10 = false;
            } else {
                C18715d c18715dM24829d = C18715d.m24829d();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                c18715dM24829d.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AtomicReference<C18715d.c> atomicReference = c18715dM24829d.f60271e;
                C18715d.c cVar = atomicReference.get();
                if (cVar == null || jElapsedRealtime - cVar.f60275b >= 1000) {
                    boolean zM24828c = C18715d.m24828c(contextM15193a);
                    atomicReference.set(new C18715d.c(jElapsedRealtime, zM24828c));
                    z11 = zM24828c;
                } else {
                    z11 = cVar.f60274a;
                }
                if (z11) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            if ((zM2324u && !zM25697d && collectionItemView.isExplicit()) || z10 || !collectionItemView.isAvailable()) {
                z12 = true;
            }
        }
        m28630u(textView, z12);
    }

    /* JADX INFO: renamed from: u */
    public static void m28630u(TextView textView, boolean z10) {
        ColorStateList textColors = textView.getTextColors();
        int colorForState = textColors.getColorForState(new int[]{-16842910}, textColors.getDefaultColor());
        boolean z11 = colorForState != textColors.getDefaultColor();
        if (z10) {
            if (!z11) {
                colorForState = (textColors.getDefaultColor() & 16777215) | 1275068416;
                textView.setTextColor(colorForState);
                Objects.toString(textView.getText());
                C15493F.m19327g(colorForState);
            } else if (textView.isEnabled()) {
                Objects.toString(textView.getText());
                C15493F.m19327g(colorForState);
                C15493F.m19327g(textColors.getDefaultColor());
                textView.setEnabled(false);
            } else {
                Objects.toString(textView.getText());
                C15493F.m19327g(colorForState);
                C15493F.m19327g(textColors.getDefaultColor());
            }
            if (textView instanceof CustomTextView) {
                CustomTextView customTextView = (CustomTextView) textView;
                Integer explicitBadgeColor = customTextView.getExplicitBadgeColor();
                if (explicitBadgeColor != null && !customTextView.f43445k) {
                    int iM19325e = C15493F.m19325e(0.3f, explicitBadgeColor.intValue());
                    Objects.toString(textView.getText());
                    C15493F.m19327g(iM19325e);
                    customTextView.setExplicitBadgeColor(Integer.valueOf(iM19325e));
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
                C15493F.m19327g(colorForState);
                C15493F.m19327g(textColors.getDefaultColor());
            } else {
                Objects.toString(textView.getText());
                C15493F.m19327g(colorForState);
                C15493F.m19327g(textColors.getDefaultColor());
                textView.setEnabled(true);
            }
        } else if (textView.getCurrentTextColor() != textColors.getDefaultColor()) {
            int defaultColor = textColors.getDefaultColor() | (-16777216);
            textView.setTextColor(defaultColor);
            Objects.toString(textView.getText());
            C15493F.m19327g(defaultColor);
        }
        if (textView instanceof CustomTextView) {
            CustomTextView customTextView2 = (CustomTextView) textView;
            Integer explicitBadgeColor2 = customTextView2.getExplicitBadgeColor();
            if (explicitBadgeColor2 != null && customTextView2.f43445k) {
                Objects.toString(textView.getText());
                C15493F.m19327g(explicitBadgeColor2.intValue());
                customTextView2.setExplicitBadgeColor(explicitBadgeColor2);
            } else if (explicitBadgeColor2 != null) {
                Objects.toString(textView.getText());
            } else {
                Objects.toString(textView.getText());
                customTextView2.setExplicitBadgeColor(null);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m28631v(View view, float f10) {
        if (f10 > 0.0f) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = (int) f10;
            Unit unit = Unit.f64582a;
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m28632w(TextView textView, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            if (collectionItemView.getContentType() == 43) {
                String title = collectionItemView.getTitle();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (title.equals(AppleMusicApplication.C10541a.m15193a().getString(R.string.menu_new_playlist))) {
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

    /* JADX INFO: renamed from: x */
    public static void m28633x(View view) {
        if (C15557f1.m19406j(view.getContext())) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) (C15557f1.m19403g().widthPixels / 3.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m28634y(View view, float f10) {
        if (f10 != 0.0f) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMarginEnd(Math.round(f10));
            view.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m28635z(View view, float f10) {
        if (f10 != 0.0f) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMarginStart(Math.round(f10));
            view.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: q8.G0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC11571R0.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8239f f71680a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC9320h.b f71681b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC9299T.d f71682c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC8234a f71683d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC18421g f71684e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f71685f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C9318g f71686g;

        public a(InterfaceC8239f interfaceC8239f, AbstractC9320h.b bVar, AbstractC9299T.d dVar, AbstractC8234a abstractC8234a, InterfaceC18421g interfaceC18421g, int i10, C9318g c9318g) {
            this.f71680a = interfaceC8239f;
            this.f71681b = bVar;
            this.f71682c = dVar;
            this.f71683d = abstractC8234a;
            this.f71684e = interfaceC18421g;
            this.f71685f = i10;
            this.f71686g = c9318g;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: c */
        public final PlayerMainFragment.EnumC13745l mo15849c() {
            return null;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: k */
        public final void mo15850k(int i10, CollectionItemView collectionItemView) {
            InterfaceC8239f interfaceC8239f = this.f71680a;
            int itemPosition = interfaceC8239f.getItemPosition(collectionItemView);
            if (itemPosition != -1) {
                interfaceC8239f.removeItemAt(itemPosition);
                if (collectionItemView instanceof SocialProfile) {
                    AbstractC9320h dataSource = this.f71681b.mo10791a();
                    C19981l.m26525g(dataSource, "dataSource");
                    AbstractC9299T.d dVar = this.f71682c;
                    C4110k0 c4110k0 = C4110k0.f13810a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C9342u c9342u = new C9342u(executorC7857b, dataSource);
                    c9342u.mo8640a(dVar.f33110a);
                    int i11 = AbstractC9299T.f33100k;
                    this.f71683d.f21180d.m13191d(AbstractC9299T.c.m13177a(C6890q.f23247a.mo6852z0(), executorC7857b, c4110k0, null, dVar, null, c9342u, null));
                }
            }
            if (interfaceC8239f.getItemCount() == 0 && (interfaceC8239f instanceof PageModule)) {
                ((C18415a) this.f71684e).mo15850k(this.f71685f, (PageModule) interfaceC8239f);
            } else {
                this.f71686g.m13163f().mo13204c();
            }
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: r */
        public final boolean mo15851r() {
            return false;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: v */
        public final boolean mo15852v() {
            return false;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: o */
        public final void mo15473o(int i10, CollectionItemView collectionItemView) {
        }
    }
}
