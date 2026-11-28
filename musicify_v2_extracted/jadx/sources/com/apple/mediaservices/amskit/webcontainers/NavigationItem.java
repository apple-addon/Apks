package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.IBarButtonItemVector;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import org.bytedeco.javacpp.BytePointer;
import p042bi.E;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u0003012B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R0\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0!2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0!2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010+\u001a\u00020*2\u0006\u0010\b\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/NavigationItem;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/NavigationItem;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/NavigationItem;", "value", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "backBarButtonItem", "getBackBarButtonItem", "()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "setBackBarButtonItem", "(Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;)V", "Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$BackgroundStyle;", "backgroundStyle", "getBackgroundStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$BackgroundStyle;", "setBackgroundStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$BackgroundStyle;)V", "", "hidesBackButton", "getHidesBackButton", "()Z", "setHidesBackButton", "(Z)V", "Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$LargeTitleDisplayMode;", "largeTitleDisplayMode", "getLargeTitleDisplayMode", "()Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$LargeTitleDisplayMode;", "setLargeTitleDisplayMode", "(Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$LargeTitleDisplayMode;)V", "", "leftBarButtonItems", "getLeftBarButtonItems", "()Ljava/util/List;", "setLeftBarButtonItems", "(Ljava/util/List;)V", "rightBarButtonItems", "getRightBarButtonItems", "setRightBarButtonItems", "", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "Companion", "BackgroundStyle", "LargeTitleDisplayMode", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NavigationItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.NavigationItem internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$BackgroundStyle;", "", "internal", "", "<init>", "(Ljava/lang/String;IB)V", "getInternal$AMSKit_fullRelease", "()B", "Default", "Transparent", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum BackgroundStyle {
        Default(com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle._default.value),
        Transparent(com.apple.mediaservices.amskit.bindings.NavigationItem.BackgroundStyle.transparent.value);

        private final byte internal;
        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$BackgroundStyle$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$BackgroundStyle;", "byte", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final BackgroundStyle fromByte$AMSKit_fullRelease(byte b10) {
                for (BackgroundStyle backgroundStyle : BackgroundStyle.getEntries()) {
                    if (backgroundStyle.getInternal() == b10) {
                        return backgroundStyle;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        BackgroundStyle(byte b10) {
            this.internal = b10;
        }

        public static p169hi.a<BackgroundStyle> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final byte getInternal() {
            return this.internal;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final NavigationItem make() {
            com.apple.mediaservices.amskit.bindings.NavigationItem navigationItemMake = com.apple.mediaservices.amskit.bindings.NavigationItem.make();
            kotlin.jvm.internal.l.f(navigationItemMake, "make(...)");
            return new NavigationItem(navigationItemMake);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$LargeTitleDisplayMode;", "", "internal", "", "<init>", "(Ljava/lang/String;IB)V", "getInternal$AMSKit_fullRelease", "()B", "Automatic", "Always", "Never", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum LargeTitleDisplayMode {
        Automatic(com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.automatic.value),
        Always(com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.always.value),
        Never(com.apple.mediaservices.amskit.bindings.NavigationItem.LargeTitleDisplayMode.never.value);

        private final byte internal;
        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$LargeTitleDisplayMode$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$LargeTitleDisplayMode;", "byte", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final LargeTitleDisplayMode fromByte$AMSKit_fullRelease(byte b10) {
                for (LargeTitleDisplayMode largeTitleDisplayMode : LargeTitleDisplayMode.getEntries()) {
                    if (largeTitleDisplayMode.getInternal() == b10) {
                        return largeTitleDisplayMode;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        LargeTitleDisplayMode(byte b10) {
            this.internal = b10;
        }

        public static p169hi.a<LargeTitleDisplayMode> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final byte getInternal() {
            return this.internal;
        }
    }

    public NavigationItem(com.apple.mediaservices.amskit.bindings.NavigationItem internal) {
        kotlin.jvm.internal.l.g(internal, "internal");
        this.internal = internal;
    }

    public static final NavigationItem make() {
        return INSTANCE.make();
    }

    public final IBarButtonItem getBackBarButtonItem() {
        com.apple.mediaservices.amskit.bindings.IBarButtonItem backBarButtonItem = this.internal.getBackBarButtonItem();
        if (backBarButtonItem.isNull()) {
            return null;
        }
        return IBarButtonItemKt.unwrap(backBarButtonItem);
    }

    public final BackgroundStyle getBackgroundStyle() {
        return BackgroundStyle.INSTANCE.fromByte$AMSKit_fullRelease(this.internal.getBackgroundStyle());
    }

    public final boolean getHidesBackButton() {
        return this.internal.getHidesBackButton();
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.NavigationItem getInternal() {
        return this.internal;
    }

    public final LargeTitleDisplayMode getLargeTitleDisplayMode() {
        return LargeTitleDisplayMode.INSTANCE.fromByte$AMSKit_fullRelease(this.internal.getLargeTitleDisplayMode());
    }

    public final List<IBarButtonItem> getLeftBarButtonItems() {
        IBarButtonItemVector leftBarButtonItems = this.internal.getLeftBarButtonItems();
        p425ui.i iVarO = p425ui.j.o(leftBarButtonItems.size());
        ArrayList arrayList = new ArrayList(p.A(iVarO, 10));
        Iterator<Long> it = iVarO.iterator();
        while (((p425ui.h) it).f76989c) {
            com.apple.mediaservices.amskit.bindings.IBarButtonItem iBarButtonItem = leftBarButtonItems.get(((E) it).a());
            kotlin.jvm.internal.l.f(iBarButtonItem, "get(...)");
            arrayList.add(IBarButtonItemKt.unwrap(iBarButtonItem));
        }
        return arrayList;
    }

    public final List<IBarButtonItem> getRightBarButtonItems() {
        IBarButtonItemVector rightBarButtonItems = this.internal.getRightBarButtonItems();
        p425ui.i iVarO = p425ui.j.o(rightBarButtonItems.size());
        ArrayList arrayList = new ArrayList(p.A(iVarO, 10));
        Iterator<Long> it = iVarO.iterator();
        while (((p425ui.h) it).f76989c) {
            com.apple.mediaservices.amskit.bindings.IBarButtonItem iBarButtonItem = rightBarButtonItems.get(((E) it).a());
            kotlin.jvm.internal.l.f(iBarButtonItem, "get(...)");
            arrayList.add(IBarButtonItemKt.unwrap(iBarButtonItem));
        }
        return arrayList;
    }

    public final String getTitle() {
        String string;
        BytePointer title = this.internal.getTitle();
        return (title == null || (string = title.getString()) == null) ? "" : string;
    }

    public final void setBackBarButtonItem(IBarButtonItem iBarButtonItem) {
        if (iBarButtonItem != null) {
            this.internal.setBackBarButtonItem(IBarButtonItemKt.nativeWrapper(iBarButtonItem));
        }
    }

    public final void setBackgroundStyle(BackgroundStyle value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.internal.setBackgroundStyle(value.getInternal());
    }

    public final void setHidesBackButton(boolean z10) {
        this.internal.setHidesBackButton(z10);
    }

    public final void setLargeTitleDisplayMode(LargeTitleDisplayMode value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.internal.setLargeTitleDisplayMode(value.getInternal());
    }

    public final void setLeftBarButtonItems(List<? extends IBarButtonItem> value) {
        kotlin.jvm.internal.l.g(value, "value");
        IBarButtonItemVector iBarButtonItemVector = new IBarButtonItemVector();
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            iBarButtonItemVector.push_back(IBarButtonItemKt.nativeWrapper((IBarButtonItem) it.next()));
        }
        this.internal.setLeftBarButtonItems(iBarButtonItemVector);
    }

    public final void setRightBarButtonItems(List<? extends IBarButtonItem> value) {
        kotlin.jvm.internal.l.g(value, "value");
        IBarButtonItemVector iBarButtonItemVector = new IBarButtonItemVector();
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            iBarButtonItemVector.push_back(IBarButtonItemKt.nativeWrapper((IBarButtonItem) it.next()));
        }
        this.internal.setRightBarButtonItems(iBarButtonItemVector);
    }

    public final void setTitle(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.internal.setTitle(value);
    }
}
