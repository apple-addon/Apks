package androidx.car.app.model;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TabContents {
    public static final String CONTENT_ID = "TAB_CONTENTS_CONTENT_ID";
    private final InterfaceC8710A mTemplate;

    /* JADX INFO: renamed from: androidx.car.app.model.TabContents$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8737a {
    }

    public TabContents(C8737a c8737a) {
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TabContents) {
            return Objects.equals(this.mTemplate, ((TabContents) obj).mTemplate);
        }
        return false;
    }

    public String getContentId() {
        return CONTENT_ID;
    }

    public InterfaceC8710A getTemplate() {
        InterfaceC8710A interfaceC8710A = this.mTemplate;
        Objects.requireNonNull(interfaceC8710A);
        return interfaceC8710A;
    }

    public int hashCode() {
        return Objects.hash(this.mTemplate);
    }

    public String toString() {
        return "[template: " + this.mTemplate + "]";
    }

    private TabContents() {
        this.mTemplate = null;
    }
}
