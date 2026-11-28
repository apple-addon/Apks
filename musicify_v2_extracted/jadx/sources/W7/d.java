package W7;

import M9.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.U;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.F;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Context f24797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f24798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24799c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Snackbar.a {
        @Override // com.google.android.material.snackbar.Snackbar.a, com.google.android.material.snackbar.BaseTransientBottomBar.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void a(Snackbar snackbar, int i10) {
            if (i10 != 3) {
                d.f24798b.remove(snackbar);
            }
            d.f24798b.size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24800a;

        static {
            int[] iArr = new int[c.values().length];
            f24800a = iArr;
            try {
                iArr[c.ADD_TO_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24800a[c.FAVORITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24800a[c.UNDO_FAVORITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24800a[c.SUGGEST_LESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24800a[c.PLAY_NEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24800a[c.ADDED_TO_QUEUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        PLAY_NEXT("PLAY_NEXT", R.drawable.ic_actionsheet_playnext),
        ADDED_TO_QUEUE("ADDED_TO_QUEUE", R.drawable.ic_actionsheet_add_to_queue),
        FAVORITE("FAVORITE", R.drawable.snackbar_favorite),
        UNDO_FAVORITE("UNDO_FAVORITE", R.drawable.snackbar_undo_favorite),
        SUGGEST_LESS("SUGGEST_LESS", R.drawable.action_sheet_suggest_less),
        ADD_TO_LIBRARY("ADD_TO_LIBRARY", R.drawable.action_sheet_add_control_added_check),
        ADD_TO_PLAYLIST("ADD_TO_PLAYLIST", R.drawable.ic_actionsheet_add_to_queue),
        ADD_TO_PLAYLIST_SONGS("ADD_TO_PLAYLIST_SONGS", R.drawable.ic_actionsheet_add_to_queue),
        PROFILE_FOLLOW("PROFILE_FOLLOW", R.drawable.action_sheet_add_control_added_check),
        PROFILE_UNFOLLOW("PROFILE_UNFOLLOW", R.drawable.action_sheet_add_control_added_check),
        PROFILE_FOLLOW_REQUESTED("PROFILE_FOLLOW_REQUESTED", R.drawable.action_sheet_add_control_added_check),
        PROFILE_FOLLOW_REQUESTCANCEL("PROFILE_FOLLOW_REQUESTCANCEL", R.drawable.action_sheet_add_control_added_check),
        PROFILE_BLOCK("PROFILE_BLOCK", R.drawable.action_sheet_add_control_added_check),
        PROFILE_REMOVE("PROFILE_REMOVE", R.drawable.action_sheet_add_control_added_check),
        PROFILE_UNBLOCK("PROFILE_UNBLOCK", R.drawable.action_sheet_add_control_added_check),
        CHROMECAST_CANT_PLAY_GENERAL("CHROMECAST_CANT_PLAY_GENERAL", R.drawable.ic_nowplaying_fullscreen_cast),
        CHROMECAST_ON_CANT_PLAY_GENERAL("CHROMECAST_ON_CANT_PLAY_GENERAL", R.drawable.ic_nowplaying_fullscreen_cast_on),
        CHROMECAST_CANT_PLAY_MUSIC_VIDEOS("CHROMECAST_CANT_PLAY_MUSIC_VIDEOS", R.drawable.ic_nowplaying_fullscreen_cast),
        CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS("CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS", R.drawable.ic_nowplaying_fullscreen_cast_on),
        CHROMECAST_CANT_PLAY_LIVE_RADIO("CHROMECAST_CANT_PLAY_LIVE_RADIO", R.drawable.ic_nowplaying_fullscreen_cast),
        CHROMECAST_ON_CANT_PLAY_LIVE_RADIO("CHROMECAST_ON_CANT_PLAY_LIVE_RADIO", R.drawable.ic_nowplaying_fullscreen_cast_on),
        SLEEPTIMER_SET("SLEEPTIMER_SET", R.drawable.action_sheet_add_control_added_check),
        SLEEPTIMER_END_OF_SHOW("SLEEPTIMER_END_OF_SHOW", R.drawable.action_sheet_add_control_added_check),
        SLEEPTIMER_END_OF_SONG("SLEEPTIMER_END_OF_SONG", R.drawable.action_sheet_add_control_added_check),
        SLEEPTIMER_END_OF_ALBUM("SLEEPTIMER_END_OF_ALBUM", R.drawable.action_sheet_add_control_added_check),
        SLEEPTIMER_END_OF_PLAYLIST("SLEEPTIMER_END_OF_PLAYLIST", R.drawable.action_sheet_add_control_added_check),
        SLEEPTIMER_END_OF_EPISODE("SLEEPTIMER_END_OF_EPISODE", R.drawable.action_sheet_add_control_added_check),
        SLEEPTIMER_CONTAINER_SET("SLEEPTIMER_CONTAINER_SET", R.drawable.action_sheet_add_control_added_check),
        SLEEPTIMER_ENDED("SLEEPTIMER_ENDED", R.drawable.action_sheet_add_control_added_check),
        SHUFFLE_UNAVAILABLE("SHUFFLE_UNAVAILABLE", R.drawable.nowplaying_shuffle),
        REPEAT_UNAVAILABLE("REPEAT_UNAVAILABLE", R.drawable.nowplaying_repeat);

        private int icon;
        private int string;

        c(String str, int i10) {
            this.string = i;
            this.icon = i10;
        }

        public final String g(int i10, String str) {
            if (str != null) {
                try {
                    if (this == ADD_TO_PLAYLIST_SONGS) {
                        if (i10 == 1) {
                            return d.f24797a.getResources().getString(R.string.snackbar_added_to_playlist_one, str);
                        }
                        return i10 == 2 ? d.f24797a.getResources().getString(R.string.snackbar_added_to_playlist_two, str) : d.f24797a.getResources().getQuantityString(R.plurals.snackbar_added_to_playlist, i10, Integer.valueOf(i10), str);
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
            return str != null ? d.f24797a.getResources().getString(this.string, str) : d.f24797a.getResources().getString(this.string);
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        f24797a = AppleMusicApplication.a.a();
        f24798b = new HashSet();
        f24799c = new a();
    }

    public static void a() {
        HashSet hashSet = f24798b;
        if (hashSet.isEmpty()) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((Snackbar) it.next()).c(3);
        }
        hashSet.clear();
    }

    public static int b(c cVar, int i10) {
        switch (b.f24800a[cVar.ordinal()]) {
            case 1:
                if (i10 == 1) {
                    return R.string.snackbar_added_library_song;
                }
                if (i10 == 2) {
                    return R.string.snackbar_added_library_music_video;
                }
                if (i10 == 3) {
                    return R.string.snackbar_added_library_album;
                }
                if (i10 == 4) {
                    return R.string.snackbar_added_library_playlist;
                }
                if (i10 == 5) {
                    return R.string.snackbar_added_library_album;
                }
                if (i10 == 26) {
                    return R.string.snackbar_added_library_tv_show;
                }
                if (i10 == 27) {
                    return R.string.snackbar_added_library_tv_episode;
                }
                if (i10 != 30) {
                    return i10 != 33 ? R.string.snackbar_added_library_default : R.string.snackbar_added_library_tv_show;
                }
                return R.string.snackbar_added_library_movie;
            case 2:
                return R.string.snackbar_favorite_default;
            case 3:
                return R.string.snackbar_undo_favorite_default;
            case 4:
                return R.string.snackbar_suggest_less_default;
            case 5:
                return R.string.snackbar_play_next;
            case 6:
                if (i10 == 1) {
                    return R.string.snackbar_add_to_queue_song;
                }
                if (i10 == 2) {
                    return R.string.snackbar_add_to_queue_music_video;
                }
                if (i10 == 3) {
                    return R.string.snackbar_add_to_queue_album;
                }
                if (i10 == 4) {
                    return R.string.snackbar_add_to_queue_playlist;
                }
                if (i10 == 5) {
                    return R.string.snackbar_add_to_queue_album;
                }
                if (i10 == 26 || i10 == 27) {
                    return R.string.snackbar_add_to_queue_tv_episode;
                }
                if (i10 != 30) {
                    return i10 != 33 ? R.string.snackbar_add_to_queue_default : R.string.snackbar_add_to_queue_tv_episode;
                }
                return R.string.snackbar_add_to_queue_movie;
            default:
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:71:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:0: B:21:0x0050->B:76:?, LOOP_END, SYNTHETIC] */
    public static Snackbar c(View view, CharSequence charSequence, int i10) {
        boolean z10;
        ViewGroup viewGroup;
        Object parent;
        ComponentCallbacksC2867o componentCallbacksC2867oI;
        View viewFindViewById = view.findViewById(R.id.player_sheet_container);
        if (view.getContext() instanceof MainActivity) {
            Context context = view.getContext();
            p pVar = p.f12358a;
            boolean z11 = context instanceof ActivityC2871t;
            p pVar2 = p.f12358a;
            if (z11) {
                pVar2.getClass();
                componentCallbacksC2867oI = p.i((ActivityC2871t) context);
            } else if (context instanceof ContextThemeWrapper) {
                Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
                ActivityC2871t activityC2871t = baseContext instanceof ActivityC2871t ? (ActivityC2871t) baseContext : null;
                if (activityC2871t != null) {
                    pVar2.getClass();
                    componentCallbacksC2867oI = p.i(activityC2871t);
                } else {
                    componentCallbacksC2867oI = null;
                }
            } else {
                componentCallbacksC2867oI = null;
            }
            if (componentCallbacksC2867oI instanceof MusicContentFragment) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        int[] iArr = Snackbar.f55069E;
        View view2 = view;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (view2 instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) view2;
                break;
            }
            if (!(view2 instanceof FrameLayout)) {
                parent = view2.getParent();
                if (parent instanceof View) {
                    view2 = (View) parent;
                } else {
                    view2 = null;
                }
                if (view2 == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            } else {
                if (view2.getId() == 16908290) {
                    viewGroup = (ViewGroup) view2;
                    break;
                }
                viewGroup2 = (ViewGroup) view2;
                parent = view2.getParent();
                if (parent instanceof View) {
                    view2 = (View) parent;
                } else {
                    view2 = null;
                }
                if (view2 == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            }
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        Context context2 = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(Snackbar.f55069E);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup, false);
        Snackbar snackbar = new Snackbar(context2, viewGroup, snackbarContentLayout, snackbarContentLayout);
        BaseTransientBottomBar.g gVar = snackbar.f55039i;
        ((SnackbarContentLayout) gVar.getChildAt(0)).getMessageView().setText(charSequence);
        snackbar.f55041k = i10;
        snackbar.h(viewFindViewById);
        ((SnackbarContentLayout) gVar.getChildAt(0)).getMessageView().setTextColor(-1);
        snackbar.a(f24799c);
        if (viewFindViewById == null && z10) {
            view.toString();
            Objects.toString(view.getContext());
            new Throwable().fillInStackTrace();
        }
        gVar.setZ(1000.0f);
        TextView textView = (TextView) gVar.findViewById(R.id.snackbar_text);
        if (textView != null) {
            i1.q(textView, null, null, false, 12);
        }
        View viewD = snackbar.d();
        if (viewD != null) {
            try {
                int i11 = BottomSheetBehavior.D(viewD).f54409n0;
                if (i11 == 3) {
                    snackbar.g(R.id.nav_bar_divider);
                } else if (i11 == 4 && ((View) viewD.getParent()).getAlpha() == 0.0f) {
                    if (f1.j(view.getContext())) {
                        snackbar.h(null);
                    } else {
                        snackbar.g(R.id.bottom_nav_view);
                    }
                }
            } catch (Exception unused) {
            }
        }
        f24798b.add(snackbar);
        return snackbar;
    }

    public static void d(Snackbar snackbar, int i10) {
        TextView textView = (TextView) snackbar.f55039i.findViewById(R.id.snackbar_text);
        Context context = f24797a;
        Drawable icon = context.getDrawable(i10);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        C4153i c4153i = C4153i.f51285a;
        l.g(icon, "icon");
        l.g(mode, "mode");
        icon.mutate();
        icon.setColorFilter(-1, mode);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(icon, (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(context.getResources().getDimensionPixelOffset(R.dimen.default_padding));
        textView.setGravity(16);
        i1.q(textView, null, null, false, 12);
    }

    public static void e(View view, int i10, c cVar, View.OnClickListener onClickListener) {
        if (view != null) {
            int iB = b(cVar, i10);
            Snackbar snackbarC = c(view, f24797a.getString(iB), -1);
            d(snackbarC, cVar.icon);
            snackbarC.f55039i.setOnClickListener(onClickListener);
            snackbarC.l();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a().getResources().getResourceEntryName(iB);
        }
    }

    public static void f(View view, c cVar, View.OnClickListener onClickListener) {
        if (view != null) {
            Snackbar snackbarC = c(view, view.getResources().getText(cVar.string), 0);
            snackbarC.k(R.string.play_on_phone, onClickListener);
            F f10 = F.f51085a;
            ((SnackbarContentLayout) snackbarC.f55039i.getChildAt(0)).getActionView().setTextColor(U.a().getColor(R.color.color_primary));
            d(snackbarC, cVar.icon);
            snackbarC.l();
        }
    }

    public static void g(View view, String str, c cVar, Snackbar.a aVar, int i10) {
        Snackbar snackbarC = c(view, str, i10);
        if (aVar != null) {
            snackbarC.a(aVar);
        }
        d(snackbarC, cVar.icon);
        snackbarC.l();
    }
}
