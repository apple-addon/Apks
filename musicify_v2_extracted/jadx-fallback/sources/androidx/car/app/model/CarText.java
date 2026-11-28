package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarText {
    private final java.util.List<androidx.car.app.model.CarText.SpanWrapper> mSpans;
    private final java.util.List<java.util.List<androidx.car.app.model.CarText.SpanWrapper>> mSpansForVariants;
    private final java.lang.String mText;
    private final java.util.List<java.lang.String> mTextVariants;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        java.lang.CharSequence mText;
        java.util.List<java.lang.CharSequence> mTextVariants;

        public Builder(java.lang.CharSequence r2) {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mTextVariants = r0
                java.util.Objects.requireNonNull(r2)
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                r1.mText = r2
                return
        }

        public androidx.car.app.model.CarText.Builder addVariant(java.lang.CharSequence r2) {
                r1 = this;
                java.util.List<java.lang.CharSequence> r0 = r1.mTextVariants
                java.util.Objects.requireNonNull(r2)
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                r0.add(r2)
                return r1
        }

        public androidx.car.app.model.CarText build() {
                r1 = this;
                androidx.car.app.model.CarText r0 = new androidx.car.app.model.CarText
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class SpanWrapper {
        private final androidx.car.app.model.CarSpan mCarSpan;
        private final int mEnd;
        private final int mFlags;
        private final int mStart;

        public SpanWrapper() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.mStart = r0
                r1.mEnd = r0
                r1.mFlags = r0
                androidx.car.app.model.CarSpan r0 = new androidx.car.app.model.CarSpan
                r0.<init>()
                r1.mCarSpan = r0
                return
        }

        public SpanWrapper(android.text.Spanned r2, androidx.car.app.model.CarSpan r3) {
                r1 = this;
                r1.<init>()
                int r0 = r2.getSpanStart(r3)
                r1.mStart = r0
                int r0 = r2.getSpanEnd(r3)
                r1.mEnd = r0
                int r2 = r2.getSpanFlags(r3)
                r1.mFlags = r2
                r1.mCarSpan = r3
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.car.app.model.CarText.SpanWrapper
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.car.app.model.CarText$SpanWrapper r5 = (androidx.car.app.model.CarText.SpanWrapper) r5
                int r1 = r4.mStart
                int r3 = r5.mStart
                if (r1 != r3) goto L29
                int r1 = r4.mEnd
                int r3 = r5.mEnd
                if (r1 != r3) goto L29
                int r1 = r4.mFlags
                int r3 = r5.mFlags
                if (r1 != r3) goto L29
                androidx.car.app.model.CarSpan r4 = r4.mCarSpan
                androidx.car.app.model.CarSpan r5 = r5.mCarSpan
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L29
                return r0
            L29:
                return r2
        }

        public androidx.car.app.model.CarSpan getCarSpan() {
                r0 = this;
                androidx.car.app.model.CarSpan r0 = r0.mCarSpan
                return r0
        }

        public int getEnd() {
                r0 = this;
                int r0 = r0.mEnd
                return r0
        }

        public int getFlags() {
                r0 = this;
                int r0 = r0.mFlags
                return r0
        }

        public int getStart() {
                r0 = this;
                int r0 = r0.mStart
                return r0
        }

        public int hashCode() {
                r3 = this;
                int r0 = r3.mStart
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r1 = r3.mEnd
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r3.mFlags
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                androidx.car.app.model.CarSpan r3 = r3.mCarSpan
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
                int r3 = java.util.Objects.hash(r3)
                return r3
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "["
                r0.<init>(r1)
                androidx.car.app.model.CarSpan r1 = r2.mCarSpan
                r0.append(r1)
                java.lang.String r1 = ": "
                r0.append(r1)
                int r1 = r2.mStart
                r0.append(r1)
                java.lang.String r1 = ", "
                r0.append(r1)
                int r1 = r2.mEnd
                r0.append(r1)
                java.lang.String r1 = ", flags: "
                r0.append(r1)
                int r2 = r2.mFlags
                java.lang.String r1 = "]"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    private CarText() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.mText = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mSpans = r0
            r1.mTextVariants = r0
            r1.mSpansForVariants = r0
            return
    }

    public CarText(androidx.car.app.model.CarText.Builder r6) {
            r5 = this;
            r5.<init>()
            java.lang.CharSequence r0 = r6.mText
            java.lang.String r0 = r0.toString()
            r5.mText = r0
            java.lang.CharSequence r0 = r6.mText
            java.util.List r0 = getSpans(r0)
            r5.mSpans = r0
            java.util.List<java.lang.CharSequence> r6 = r6.mTextVariants
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
        L20:
            int r3 = r6.size()
            if (r2 >= r3) goto L3d
            java.lang.Object r3 = r6.get(r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r4 = r3.toString()
            r0.add(r4)
            java.util.List r3 = getSpans(r3)
            r1.add(r3)
            int r2 = r2 + 1
            goto L20
        L3d:
            java.util.List r6 = Bi.e.l(r0)
            r5.mTextVariants = r6
            java.util.List r6 = Bi.e.l(r1)
            r5.mSpansForVariants = r6
            return
    }

    public CarText(java.lang.CharSequence r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = r2.toString()
            r1.mText = r0
            java.util.List r2 = getSpans(r2)
            r1.mSpans = r2
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r1.mTextVariants = r2
            r1.mSpansForVariants = r2
            return
    }

    public static androidx.car.app.model.CarText create(java.lang.CharSequence r1) {
            androidx.car.app.model.CarText r0 = new androidx.car.app.model.CarText
            java.util.Objects.requireNonNull(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.<init>(r1)
            return r0
    }

    private static java.lang.CharSequence getCharSequence(java.lang.String r4, java.util.List<androidx.car.app.model.CarText.SpanWrapper> r5) {
            android.text.SpannableString r0 = new android.text.SpannableString
            r0.<init>(r4)
            if (r5 == 0) goto L8
            goto La
        L8:
            java.util.List r5 = java.util.Collections.EMPTY_LIST
        La:
            java.util.Iterator r4 = r5.iterator()
        Le:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L2e
            java.lang.Object r5 = r4.next()
            androidx.car.app.model.CarText$SpanWrapper r5 = (androidx.car.app.model.CarText.SpanWrapper) r5
            androidx.car.app.model.CarSpan r1 = r5.getCarSpan()
            int r2 = r5.getStart()
            int r3 = r5.getEnd()
            int r5 = r5.getFlags()
            r0.setSpan(r1, r2, r3, r5)
            goto Le
        L2e:
            return r0
    }

    private static java.util.List<androidx.car.app.model.CarText.SpanWrapper> getSpans(java.lang.CharSequence r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r6 instanceof android.text.Spanned
            if (r1 == 0) goto L2d
            r1 = r6
            android.text.Spanned r1 = (android.text.Spanned) r1
            int r6 = r6.length()
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            r3 = 0
            java.lang.Object[] r6 = r1.getSpans(r3, r6, r2)
            int r2 = r6.length
        L18:
            if (r3 >= r2) goto L2d
            r4 = r6[r3]
            boolean r5 = r4 instanceof androidx.car.app.model.CarSpan
            if (r5 == 0) goto L2a
            androidx.car.app.model.CarText$SpanWrapper r5 = new androidx.car.app.model.CarText$SpanWrapper
            androidx.car.app.model.CarSpan r4 = (androidx.car.app.model.CarSpan) r4
            r5.<init>(r1, r4)
            r0.add(r5)
        L2a:
            int r3 = r3 + 1
            goto L18
        L2d:
            java.util.List r6 = Bi.e.l(r0)
            return r6
    }

    public static boolean isNullOrEmpty(androidx.car.app.model.CarText r0) {
            if (r0 == 0) goto Lb
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9
            goto Lb
        L9:
            r0 = 0
            return r0
        Lb:
            r0 = 1
            return r0
    }

    public static java.lang.String toShortString(androidx.car.app.model.CarText r3) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            java.lang.String r3 = r3.toString()
            int r0 = r3.length()
            r1 = 16
            if (r0 > r1) goto L11
            return r3
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = 8
            java.lang.String r1 = r3.substring(r1, r2)
            r0.append(r1)
            java.lang.String r1 = "~"
            r0.append(r1)
            int r1 = r3.length()
            int r1 = r1 - r2
            java.lang.String r3 = r3.substring(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.CarText
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.CarText r5 = (androidx.car.app.model.CarText) r5
            java.lang.String r1 = r4.mText
            java.lang.String r3 = r5.mText
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L35
            java.util.List<androidx.car.app.model.CarText$SpanWrapper> r1 = r4.mSpans
            java.util.List<androidx.car.app.model.CarText$SpanWrapper> r3 = r5.mSpans
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L35
            java.util.List<java.lang.String> r1 = r4.mTextVariants
            java.util.List<java.lang.String> r3 = r5.mTextVariants
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L35
            java.util.List<java.util.List<androidx.car.app.model.CarText$SpanWrapper>> r4 = r4.mSpansForVariants
            java.util.List<java.util.List<androidx.car.app.model.CarText$SpanWrapper>> r5 = r5.mSpansForVariants
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L35
            return r0
        L35:
            return r2
    }

    public java.util.List<androidx.car.app.model.CarText.SpanWrapper> getSpans() {
            r0 = this;
            java.util.List<androidx.car.app.model.CarText$SpanWrapper> r0 = r0.mSpans
            return r0
    }

    public java.util.List<java.util.List<androidx.car.app.model.CarText.SpanWrapper>> getSpansForVariants() {
            r0 = this;
            java.util.List<java.util.List<androidx.car.app.model.CarText$SpanWrapper>> r0 = r0.mSpansForVariants
            return r0
    }

    public java.util.List<java.lang.CharSequence> getVariants() {
            r4 = this;
            java.util.List<java.lang.String> r0 = r4.mTextVariants
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            return r4
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L11:
            java.util.List<java.lang.String> r2 = r4.mTextVariants
            int r2 = r2.size()
            if (r1 >= r2) goto L33
            java.util.List<java.lang.String> r2 = r4.mTextVariants
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            java.util.List<java.util.List<androidx.car.app.model.CarText$SpanWrapper>> r3 = r4.mSpansForVariants
            java.lang.Object r3 = r3.get(r1)
            java.util.List r3 = (java.util.List) r3
            java.lang.CharSequence r2 = getCharSequence(r2, r3)
            r0.add(r2)
            int r1 = r1 + 1
            goto L11
        L33:
            java.util.List r4 = java.util.Collections.unmodifiableList(r0)
            return r4
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.mText
            java.util.List<androidx.car.app.model.CarText$SpanWrapper> r1 = r3.mSpans
            java.util.List<java.lang.String> r2 = r3.mTextVariants
            java.util.List<java.util.List<androidx.car.app.model.CarText$SpanWrapper>> r3 = r3.mSpansForVariants
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public boolean isEmpty() {
            r0 = this;
            java.lang.String r0 = r0.mText
            boolean r0 = r0.isEmpty()
            return r0
    }

    public java.lang.CharSequence toCharSequence() {
            r1 = this;
            java.lang.String r0 = r1.mText
            java.util.List<androidx.car.app.model.CarText$SpanWrapper> r1 = r1.mSpans
            java.lang.CharSequence r1 = getCharSequence(r0, r1)
            return r1
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.mText
            return r0
    }
}
