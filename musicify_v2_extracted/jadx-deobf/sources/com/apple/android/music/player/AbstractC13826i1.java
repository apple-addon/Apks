package com.apple.android.music.player;

import android.util.Pair;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AbstractC9399D;
import com.apple.android.music.collection.mediaapi.fragment.C10959b;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;
import p712ja.C19441i0;

/* JADX INFO: renamed from: com.apple.android.music.player.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13826i1<VH extends RecyclerView.AbstractC9399D> extends RecyclerView.AbstractC9405f<VH> {

    /* JADX INFO: renamed from: h */
    public static final String f48230h = AbstractC13826i1.class.getSimpleName().concat(".PAYLOAD_TOGGLE_TRANSLATION");

    /* JADX INFO: renamed from: i */
    public static final String f48231i = AbstractC13826i1.class.getSimpleName().concat(".PAYLOAD_TOGGLE_PRONUNCIATION");

    /* JADX INFO: renamed from: d */
    public boolean f48232d;

    /* JADX INFO: renamed from: e */
    public boolean f48233e;

    /* JADX INFO: renamed from: f */
    public boolean f48234f;

    /* JADX INFO: renamed from: g */
    public final C10959b f48235g = new C10959b(this, 3);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.player.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: com.apple.android.music.player.i1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final ViewDataBinding f48236u;

        /* JADX INFO: renamed from: v */
        public String f48237v;

        /* JADX INFO: renamed from: w */
        public String f48238w;

        /* JADX INFO: renamed from: x */
        public String f48239x;

        /* JADX INFO: renamed from: y */
        public final LinkedHashSet f48240y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewDataBinding binding) {
            super(binding.f31017d);
            C19981l.m26525g(binding, "binding");
            this.f48236u = binding;
            this.f48240y = new LinkedHashSet();
        }
    }

    /* JADX INFO: renamed from: A */
    public static boolean m17461A(TreeSet treeSet) {
        C19981l.m26525g(treeSet, "<this>");
        int iIntValue = ((Number) treeSet.last()).intValue();
        Object objFirst = treeSet.first();
        C19981l.m26524f(objFirst, "first(...)");
        return iIntValue - ((Number) objFirst).intValue() == treeSet.size() - 1;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m17462E(TreeSet treeSet, Collection query) {
        C19981l.m26525g(treeSet, "<this>");
        C19981l.m26525g(query, "query");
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

    /* JADX INFO: renamed from: B */
    public abstract boolean mo17162B();

    /* JADX INFO: renamed from: C */
    public final boolean m17463C() {
        return C19441i0.m25791c() == EnumC13614O.LYRICS || !this.f48234f;
    }

    /* JADX INFO: renamed from: D */
    public abstract boolean mo17163D();

    /* JADX INFO: renamed from: F */
    public abstract int mo17164F(int i10, boolean z10);

    /* JADX INFO: renamed from: G */
    public abstract void mo17165G(RecyclerView.AbstractC9399D abstractC9399D);

    /* JADX INFO: renamed from: H */
    public abstract void mo17166H(RecyclerView.AbstractC9399D abstractC9399D);

    /* JADX INFO: renamed from: I */
    public abstract void mo17167I(RecyclerView.AbstractC9399D abstractC9399D);

    /* JADX INFO: renamed from: J */
    public abstract void mo17168J();

    /* JADX INFO: renamed from: K */
    public abstract void mo17169K();

    /* JADX INFO: renamed from: L */
    public abstract void mo17170L();

    /* JADX INFO: renamed from: M */
    public abstract void mo17171M(RecyclerView.AbstractC9399D abstractC9399D);

    /* JADX INFO: renamed from: N */
    public abstract void mo17172N(RecyclerView.AbstractC9399D abstractC9399D);

    /* JADX INFO: renamed from: O */
    public abstract void mo17173O();

    /* JADX INFO: renamed from: P */
    public abstract void mo17174P(List list, int i10, Pair... pairArr);

    /* JADX INFO: renamed from: Q */
    public abstract void mo17175Q(boolean z10);

    /* JADX INFO: renamed from: R */
    public abstract void mo17176R(boolean z10);

    /* JADX INFO: renamed from: S */
    public abstract void mo17177S(SongInfo.SongInfoPtr songInfoPtr);

    /* JADX INFO: renamed from: w */
    public abstract void mo17196w();

    /* JADX INFO: renamed from: x */
    public abstract TreeSet mo17197x();

    /* JADX INFO: renamed from: y */
    public abstract C15353j mo17198y();

    /* JADX INFO: renamed from: z */
    public abstract SongInfo.SongInfoPtr mo17199z();
}
