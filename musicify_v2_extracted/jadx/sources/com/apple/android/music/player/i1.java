package com.apple.android.music.player;

import android.util.Pair;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.D;
import com.apple.android.music.collection.mediaapi.fragment.C3267b;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import p202ja.C5120i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1<VH extends RecyclerView.D> extends RecyclerView.f<VH> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f46956h = i1.class.getSimpleName().concat(".PAYLOAD_TOGGLE_TRANSLATION");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f46957i = i1.class.getSimpleName().concat(".PAYLOAD_TOGGLE_PRONUNCIATION");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f46959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f46960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3267b f46961g = new C3267b(this, 3);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a BG_WORD_HIGHLIGHT_IDS;
        public static final a PAUSE_REQUESTED;
        public static final a PLAYBACK_POSITION;
        public static final a WORD_HIGHLIGHT_IDS;

        static {
            a aVar = new a("PLAYBACK_POSITION", 0);
            PLAYBACK_POSITION = aVar;
            a aVar2 = new a("PAUSE_REQUESTED", 1);
            PAUSE_REQUESTED = aVar2;
            a aVar3 = new a("WORD_HIGHLIGHT_IDS", 2);
            WORD_HIGHLIGHT_IDS = aVar3;
            a aVar4 = new a("BG_WORD_HIGHLIGHT_IDS", 3);
            BG_WORD_HIGHLIGHT_IDS = aVar4;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final ViewDataBinding f46962u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f46963v;
        public String w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f46964x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final LinkedHashSet f46965y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewDataBinding binding) {
            super(binding.f30564d);
            kotlin.jvm.internal.l.g(binding, "binding");
            this.f46962u = binding;
            this.f46965y = new LinkedHashSet();
        }
    }

    public static boolean A(TreeSet treeSet) {
        kotlin.jvm.internal.l.g(treeSet, "<this>");
        int iIntValue = ((Number) treeSet.last()).intValue();
        Object objFirst = treeSet.first();
        kotlin.jvm.internal.l.f(objFirst, "first(...)");
        return iIntValue - ((Number) objFirst).intValue() == treeSet.size() - 1;
    }

    public static boolean E(TreeSet treeSet, Collection query) {
        kotlin.jvm.internal.l.g(treeSet, "<this>");
        kotlin.jvm.internal.l.g(query, "query");
        if (query.size() > treeSet.size()) {
            return false;
        }
        Iterator it = query.iterator();
        while (it.hasNext()) {
            if (!treeSet.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract boolean B();

    public final boolean C() {
        return C5120i0.c() == O.LYRICS || !this.f46960f;
    }

    public abstract boolean D();

    public abstract int F(int i10, boolean z10);

    public abstract void G(RecyclerView.D d10);

    public abstract void H(RecyclerView.D d10);

    public abstract void I(RecyclerView.D d10);

    public abstract void J();

    public abstract void K();

    public abstract void L();

    public abstract void M(RecyclerView.D d10);

    public abstract void N(RecyclerView.D d10);

    public abstract void O();

    public abstract void P(List list, int i10, Pair... pairArr);

    public abstract void Q(boolean z10);

    public abstract void R(boolean z10);

    public abstract void S(SongInfo.SongInfoPtr songInfoPtr);

    public abstract void w();

    public abstract TreeSet x();

    public abstract com.apple.android.music.ttml.j y();

    public abstract SongInfo.SongInfoPtr z();
}
