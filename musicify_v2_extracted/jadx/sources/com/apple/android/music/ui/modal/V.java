package com.apple.android.music.ui.modal;

import Sb.B1;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V extends C4086a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<b> f50797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f50798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f50799f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a HORIZONTAL;
        public static final a VERTICAL;

        static {
            a aVar = new a("HORIZONTAL", 0);
            HORIZONTAL = aVar;
            a aVar2 = new a("VERTICAL", 1);
            VERTICAL = aVar2;
            a[] aVarArr = {aVar, aVar2};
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

    public V() {
        this(null, null, null, null, 63);
    }

    public V(String str, String str2, List list, a layout, int i10) {
        str = (i10 & 1) != 0 ? null : str;
        str2 = (i10 & 2) != 0 ? null : str2;
        list = (i10 & 4) != 0 ? p042bi.x.f36258a : list;
        layout = (i10 & 8) != 0 ? a.HORIZONTAL : layout;
        boolean z10 = (i10 & 16) == 0;
        B1 b10 = new B1(3);
        kotlin.jvm.internal.l.g(layout, "layout");
        super(str, str2, b10);
        this.f50797d = list;
        this.f50798e = layout;
        this.f50799f = z10;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f50800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.a<Unit> f50802c;

        public b(String str, boolean z10, p308oi.a<Unit> onClick) {
            kotlin.jvm.internal.l.g(onClick, "onClick");
            this.f50800a = str;
            this.f50801b = z10;
            this.f50802c = onClick;
        }

        public /* synthetic */ b(String str, p308oi.a aVar, int i10) {
            this(str, false, (p308oi.a<Unit>) ((i10 & 4) != 0 ? new Vb.O(4) : aVar));
        }
    }
}
