package com.apple.android.music.commerce.jsinterface.toolbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ScriptButton {
    private static final java.lang.String PROPERTY_SEPARATOR = "|";
    private static final java.lang.String TAG = "ScriptButton";
    private java.lang.String action;
    private java.lang.Boolean enabled;
    private java.lang.String hiddenField;
    private int position;
    private java.lang.String style;
    private java.lang.String title;

    public ScriptButton() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.enabled = r0
            return
    }

    @android.webkit.JavascriptInterface
    public void createPropertiesFromString(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L32
            java.util.StringTokenizer r0 = new java.util.StringTokenizer
            java.lang.String r1 = "|"
            r0.<init>(r3, r1)
            java.lang.String r3 = r0.nextToken()
            r2.setTitle(r3)
            boolean r3 = r0.hasMoreTokens()
            if (r3 == 0) goto L32
            java.lang.String r3 = r0.nextToken()
            r2.setAction(r3)
            java.lang.String r3 = r0.nextToken()
            r2.setStyle(r3)
            java.lang.String r3 = r0.nextToken()
            r2.setEnabled(r3)
            java.lang.String r3 = r0.nextToken()
            r2.setHiddenField(r3)
        L32:
            return
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getAction() {
            r0 = this;
            java.lang.String r0 = r0.action
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.Boolean getEnabled() {
            r0 = this;
            java.lang.Boolean r0 = r0.enabled
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getHiddenField() {
            r0 = this;
            java.lang.String r0 = r0.hiddenField
            return r0
    }

    public int getPosition() {
            r0 = this;
            int r0 = r0.position
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getStyle() {
            r0 = this;
            java.lang.String r0 = r0.style
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    @android.webkit.JavascriptInterface
    public void setAction(java.lang.String r1) {
            r0 = this;
            r0.action = r1
            return
    }

    @android.webkit.JavascriptInterface
    public void setEnabled(java.lang.String r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.enabled = r1
            return
    }

    @android.webkit.JavascriptInterface
    public void setHiddenField(java.lang.String r1) {
            r0 = this;
            r0.hiddenField = r1
            return
    }

    public void setPosition(int r1) {
            r0 = this;
            r0.position = r1
            return
    }

    @android.webkit.JavascriptInterface
    public void setStyle(java.lang.String r1) {
            r0 = this;
            r0.style = r1
            return
    }

    @android.webkit.JavascriptInterface
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    @android.webkit.JavascriptInterface
    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.title
            r0.append(r1)
            java.lang.String r1 = "|"
            r0.append(r1)
            java.lang.String r2 = r3.action
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.style
            r0.append(r2)
            r0.append(r1)
            java.lang.Boolean r2 = r3.enabled
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r0.append(r2)
            r0.append(r1)
            java.lang.String r3 = r3.hiddenField
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
