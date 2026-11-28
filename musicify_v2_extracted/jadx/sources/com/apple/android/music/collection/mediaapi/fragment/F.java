package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface F {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f38723s = a.f38724a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f38724a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f38725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f38726c;

        static {
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            f38725b = A.c.d(h3.b(F.class).h(), ".display_text");
            f38726c = A.c.d(h3.b(F.class).h(), ".display_title");
        }
    }

    default boolean a0(F f10) {
        return requireContext().getResources().getBoolean(R.bool.is_tablet) ? f10 instanceof E : f10 instanceof CollectionNotesBottomSheetFragment;
    }

    void dismiss();

    default boolean e(F f10, androidx.fragment.app.G g10) {
        String string;
        boolean zA0 = a0(f10);
        if (!zA0) {
            dismiss();
            p297o7.E e10 = new p297o7.E(requireContext());
            Bundle arguments = getArguments();
            String string2 = null;
            a aVar = f38723s;
            if (arguments != null) {
                aVar.getClass();
                string = arguments.getString(a.f38726c);
            } else {
                string = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                aVar.getClass();
                string2 = arguments2.getString(a.f38725b);
            }
            e10.N0(string, string2);
        }
        return zA0;
    }

    Bundle getArguments();

    Context requireContext();
}
