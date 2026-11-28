package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import com.apple.android.music.R;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import p000A.C0002c;
import p792o7.C21062E;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC10814F {

    /* JADX INFO: renamed from: s */
    public static final a f39894s = a.f39895a;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f39895a = new a();

        /* JADX INFO: renamed from: b */
        public static final String f39896b;

        /* JADX INFO: renamed from: c */
        public static final String f39897c;

        static {
            C19966H c19966h = C19965G.f64588a;
            f39896b = C0002c.m10d(c19966h.mo26494b(InterfaceC10814F.class).mo26514h(), ".display_text");
            f39897c = C0002c.m10d(c19966h.mo26494b(InterfaceC10814F.class).mo26514h(), ".display_title");
        }
    }

    /* JADX INFO: renamed from: a0 */
    default boolean m15475a0(InterfaceC10814F interfaceC10814F) {
        return requireContext().getResources().getBoolean(R.bool.is_tablet) ? interfaceC10814F instanceof C10811E : interfaceC10814F instanceof CollectionNotesBottomSheetFragment;
    }

    void dismiss();

    /* JADX INFO: renamed from: e */
    default boolean m15476e(InterfaceC10814F interfaceC10814F, AbstractC8989G abstractC8989G) {
        String string;
        boolean zM15475a0 = m15475a0(interfaceC10814F);
        if (!zM15475a0) {
            dismiss();
            C21062E c21062e = new C21062E(requireContext());
            Bundle arguments = getArguments();
            String string2 = null;
            a aVar = f39894s;
            if (arguments != null) {
                aVar.getClass();
                string = arguments.getString(a.f39897c);
            } else {
                string = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                aVar.getClass();
                string2 = arguments2.getString(a.f39896b);
            }
            c21062e.m27834N0(string, string2);
        }
        return zM15475a0;
    }

    Bundle getArguments();

    Context requireContext();
}
