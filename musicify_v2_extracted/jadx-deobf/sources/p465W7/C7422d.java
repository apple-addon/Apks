package p465W7;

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
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10595U;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p262M9.C3671p;

/* JADX INFO: renamed from: W7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7422d {

    /* JADX INFO: renamed from: a */
    public static final Context f25127a;

    /* JADX INFO: renamed from: b */
    public static final HashSet f25128b;

    /* JADX INFO: renamed from: c */
    public static final a f25129c;

    /* JADX INFO: renamed from: W7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Snackbar.C17660a {
        @Override // com.google.android.material.snackbar.Snackbar.C17660a, com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC17657e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void mo1473a(Snackbar snackbar, int i10) {
            if (i10 != 3) {
                C7422d.f25128b.remove(snackbar);
            }
            C7422d.f25128b.size();
        }
    }

    /* JADX INFO: renamed from: W7.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25130a;

        static {
            int[] iArr = new int[c.values().length];
            f25130a = iArr;
            try {
                iArr[c.ADD_TO_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25130a[c.FAVORITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25130a[c.UNDO_FAVORITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25130a[c.SUGGEST_LESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25130a[c.PLAY_NEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25130a[c.ADDED_TO_QUEUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: W7.d$c */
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

        /* JADX INFO: renamed from: g */
        public final String m9871g(int i10, String str) {
            if (str != null) {
                try {
                    if (this == ADD_TO_PLAYLIST_SONGS) {
                        if (i10 == 1) {
                            return C7422d.f25127a.getResources().getString(R.string.snackbar_added_to_playlist_one, str);
                        }
                        return i10 == 2 ? C7422d.f25127a.getResources().getString(R.string.snackbar_added_to_playlist_two, str) : C7422d.f25127a.getResources().getQuantityString(R.plurals.snackbar_added_to_playlist, i10, Integer.valueOf(i10), str);
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
            return str != null ? C7422d.f25127a.getResources().getString(this.string, str) : C7422d.f25127a.getResources().getString(this.string);
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        f25127a = AppleMusicApplication.C10541a.m15193a();
        f25128b = new HashSet();
        f25129c = new a();
    }

    /* JADX INFO: renamed from: a */
    public static void m9862a() {
        HashSet hashSet = f25128b;
        if (hashSet.isEmpty()) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((Snackbar) it.next()).m22482c(3);
        }
        hashSet.clear();
    }

    /* JADX INFO: renamed from: b */
    public static int m9863b(c cVar, int i10) {
        switch (b.f25130a[cVar.ordinal()]) {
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
    /* JADX INFO: renamed from: c */
    public static Snackbar m9864c(View view, CharSequence charSequence, int i10) {
        boolean z10;
        ViewGroup viewGroup;
        Object parent;
        ComponentCallbacksC9028o componentCallbacksC9028oM5692i;
        View viewFindViewById = view.findViewById(R.id.player_sheet_container);
        if (view.getContext() instanceof MainActivity) {
            Context context = view.getContext();
            C3671p c3671p = C3671p.f12510a;
            boolean z11 = context instanceof ActivityC9033t;
            C3671p c3671p2 = C3671p.f12510a;
            if (z11) {
                c3671p2.getClass();
                componentCallbacksC9028oM5692i = C3671p.m5692i((ActivityC9033t) context);
            } else if (context instanceof ContextThemeWrapper) {
                Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
                ActivityC9033t activityC9033t = baseContext instanceof ActivityC9033t ? (ActivityC9033t) baseContext : null;
                if (activityC9033t != null) {
                    c3671p2.getClass();
                    componentCallbacksC9028oM5692i = C3671p.m5692i(activityC9033t);
                } else {
                    componentCallbacksC9028oM5692i = null;
                }
            } else {
                componentCallbacksC9028oM5692i = null;
            }
            if (componentCallbacksC9028oM5692i instanceof MusicContentFragment) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        int[] iArr = Snackbar.f56537E;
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
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(Snackbar.f56537E);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup, false);
        Snackbar snackbar = new Snackbar(context2, viewGroup, snackbarContentLayout, snackbarContentLayout);
        BaseTransientBottomBar.C17659g c17659g = snackbar.f56504i;
        ((SnackbarContentLayout) c17659g.getChildAt(0)).getMessageView().setText(charSequence);
        snackbar.f56506k = i10;
        snackbar.m22487h(viewFindViewById);
        ((SnackbarContentLayout) c17659g.getChildAt(0)).getMessageView().setTextColor(-1);
        snackbar.m22480a(f25129c);
        if (viewFindViewById == null && z10) {
            view.toString();
            Objects.toString(view.getContext());
            new Throwable().fillInStackTrace();
        }
        c17659g.setZ(1000.0f);
        TextView textView = (TextView) c17659g.findViewById(R.id.snackbar_text);
        if (textView != null) {
            C15566i1.m19449q(textView, null, null, false, 12);
        }
        View viewM22483d = snackbar.m22483d();
        if (viewM22483d != null) {
            try {
                int i11 = BottomSheetBehavior.m22228D(viewM22483d).f55859n0;
                if (i11 == 3) {
                    snackbar.m22486g(R.id.nav_bar_divider);
                } else if (i11 == 4 && ((View) viewM22483d.getParent()).getAlpha() == 0.0f) {
                    if (C15557f1.m19406j(view.getContext())) {
                        snackbar.m22487h(null);
                    } else {
                        snackbar.m22486g(R.id.bottom_nav_view);
                    }
                }
            } catch (Exception unused) {
            }
        }
        f25128b.add(snackbar);
        return snackbar;
    }

    /* JADX INFO: renamed from: d */
    public static void m9865d(Snackbar snackbar, int i10) {
        TextView textView = (TextView) snackbar.f56504i.findViewById(R.id.snackbar_text);
        Context context = f25127a;
        Drawable icon = context.getDrawable(i10);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        C15564i c15564i = C15564i.f52666a;
        C19981l.m26525g(icon, "icon");
        C19981l.m26525g(mode, "mode");
        icon.mutate();
        icon.setColorFilter(-1, mode);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(icon, (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(context.getResources().getDimensionPixelOffset(R.dimen.default_padding));
        textView.setGravity(16);
        C15566i1.m19449q(textView, null, null, false, 12);
    }

    /* JADX INFO: renamed from: e */
    public static void m9866e(View view, int i10, c cVar, View.OnClickListener onClickListener) {
        if (view != null) {
            int iM9863b = m9863b(cVar, i10);
            Snackbar snackbarM9864c = m9864c(view, f25127a.getString(iM9863b), -1);
            m9865d(snackbarM9864c, cVar.icon);
            snackbarM9864c.f56504i.setOnClickListener(onClickListener);
            snackbarM9864c.m22495l();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a().getResources().getResourceEntryName(iM9863b);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m9867f(View view, c cVar, View.OnClickListener onClickListener) {
        if (view != null) {
            Snackbar snackbarM9864c = m9864c(view, view.getResources().getText(cVar.string), 0);
            snackbarM9864c.m22494k(R.string.play_on_phone, onClickListener);
            C15493F c15493f = C15493F.f52463a;
            ((SnackbarContentLayout) snackbarM9864c.f56504i.getChildAt(0)).getActionView().setTextColor(C10595U.m15213a().getColor(R.color.color_primary));
            m9865d(snackbarM9864c, cVar.icon);
            snackbarM9864c.m22495l();
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m9868g(View view, String str, c cVar, Snackbar.C17660a c17660a, int i10) {
        Snackbar snackbarM9864c = m9864c(view, str, i10);
        if (c17660a != null) {
            snackbarM9864c.m22480a(c17660a);
        }
        m9865d(snackbarM9864c, cVar.icon);
        snackbarM9864c.m22495l();
    }
}
