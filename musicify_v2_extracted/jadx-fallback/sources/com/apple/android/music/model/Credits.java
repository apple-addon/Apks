package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Credits extends com.apple.android.music.model.BaseContentItem {
    private java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> credits;
    private android.text.style.TextAppearanceSpan detailTextStyle;
    private java.lang.String title;
    private android.text.style.TextAppearanceSpan titleTextStyle;

    public Credits(java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r2, java.lang.String r3, android.text.style.TextAppearanceSpan r4, android.text.style.TextAppearanceSpan r5) {
            r1 = this;
            r0 = 28
            r1.<init>(r0)
            r1.credits = r2
            r1.titleTextStyle = r4
            r1.detailTextStyle = r5
            r1.setTitle(r3)
            return
    }

    private static java.lang.String UppercaseFirstLetters(java.lang.String r4) {
            char[] r4 = r4.toCharArray()
            r0 = 1
            r1 = 0
            r2 = r1
        L7:
            int r3 = r4.length
            if (r2 >= r3) goto L27
            char r3 = r4[r2]
            boolean r3 = java.lang.Character.isLetter(r3)
            if (r3 == 0) goto L1e
            if (r0 == 0) goto L1c
            char r0 = r4[r2]
            char r0 = java.lang.Character.toUpperCase(r0)
            r4[r2] = r0
        L1c:
            r0 = r1
            goto L24
        L1e:
            char r0 = r4[r2]
            boolean r0 = java.lang.Character.isWhitespace(r0)
        L24:
            int r2 = r2 + 1
            goto L7
        L27:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r4)
            return r0
    }

    private android.text.SpannableStringBuilder getCastAndCrewSpannable(boolean r18) {
            r17 = this;
            r0 = r17
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            r1.<init>()
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r2 = r0.credits
            int r2 = r2.size()
            int r3 = r2 / 2
            int r2 = r2 - r3
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r3 = r0.credits
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
            r4 = 1
        L1b:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Ld7
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            if (r18 == 0) goto L2d
            if (r4 <= r2) goto L32
            goto Ld7
        L2d:
            if (r4 > r2) goto L32
        L2f:
            int r4 = r4 + 1
            goto L1b
        L32:
            android.text.style.TextAppearanceSpan r6 = new android.text.style.TextAppearanceSpan
            android.text.style.TextAppearanceSpan r7 = r0.titleTextStyle
            java.lang.String r7 = r7.getFamily()
            android.text.style.TextAppearanceSpan r8 = r0.titleTextStyle
            int r8 = r8.getTextStyle()
            android.text.style.TextAppearanceSpan r9 = r0.titleTextStyle
            int r9 = r9.getTextSize()
            android.text.style.TextAppearanceSpan r10 = r0.titleTextStyle
            android.content.res.ColorStateList r10 = r10.getTextColor()
            android.text.style.TextAppearanceSpan r11 = r0.titleTextStyle
            android.content.res.ColorStateList r11 = r11.getLinkTextColor()
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.Object r7 = r5.getValue()
            java.util.List r7 = (java.util.List) r7
            int r7 = r7.size()
            if (r7 <= 0) goto L2f
            android.text.SpannableString r7 = new android.text.SpannableString
            java.lang.Object r8 = r5.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = UppercaseFirstLetters(r8)
            r7.<init>(r8)
            int r8 = r7.length()
            r9 = 0
            r10 = 33
            r7.setSpan(r6, r9, r8, r10)
            r1.append(r7)
            java.lang.String r6 = "\n"
            r1.append(r6)
            java.lang.Object r5 = r5.getValue()
            java.util.List r5 = (java.util.List) r5
            java.util.Iterator r5 = r5.iterator()
        L8c:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Ld2
            java.lang.Object r7 = r5.next()
            com.apple.android.music.model.Link r7 = (com.apple.android.music.model.Link) r7
            android.text.style.TextAppearanceSpan r11 = new android.text.style.TextAppearanceSpan
            android.text.style.TextAppearanceSpan r8 = r0.detailTextStyle
            java.lang.String r12 = r8.getFamily()
            android.text.style.TextAppearanceSpan r8 = r0.detailTextStyle
            int r13 = r8.getTextStyle()
            android.text.style.TextAppearanceSpan r8 = r0.detailTextStyle
            int r14 = r8.getTextSize()
            android.text.style.TextAppearanceSpan r8 = r0.detailTextStyle
            android.content.res.ColorStateList r15 = r8.getTextColor()
            android.text.style.TextAppearanceSpan r8 = r0.detailTextStyle
            android.content.res.ColorStateList r16 = r8.getLinkTextColor()
            r11.<init>(r12, r13, r14, r15, r16)
            android.text.SpannableString r8 = new android.text.SpannableString
            java.lang.String r7 = r7.getTitle()
            r8.<init>(r7)
            int r7 = r8.length()
            r8.setSpan(r11, r9, r7, r10)
            r1.append(r8)
            r1.append(r6)
            goto L8c
        Ld2:
            r1.append(r6)
            goto L2f
        Ld7:
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public android.text.SpannableStringBuilder getLeftCrew() {
            r1 = this;
            r0 = 1
            android.text.SpannableStringBuilder r1 = r1.getCastAndCrewSpannable(r0)
            return r1
    }

    public android.text.SpannableStringBuilder getRightCrew() {
            r1 = this;
            r0 = 0
            android.text.SpannableStringBuilder r1 = r1.getCastAndCrewSpannable(r0)
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            android.text.SpannableStringBuilder r0 = r0.getLeftCrew()
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }
}
