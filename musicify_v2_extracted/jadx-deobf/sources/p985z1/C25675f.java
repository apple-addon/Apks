package p985z1;

import android.text.Editable;
import java.util.ArrayList;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: renamed from: z1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25675f implements ContentHandler {

    /* JADX INFO: renamed from: a */
    public final ContentHandler f88280a;

    /* JADX INFO: renamed from: b */
    public final Editable f88281b;

    /* JADX INFO: renamed from: c */
    public int f88282c;

    /* JADX INFO: renamed from: d */
    public C25679j f88283d;

    public C25675f(ContentHandler contentHandler, Editable editable) {
        this.f88280a = contentHandler;
        this.f88281b = editable;
    }

    /* JADX INFO: renamed from: a */
    public final void m32029a() {
        C25679j c25679j = this.f88283d;
        if (c25679j != null) {
            Editable editable = this.f88281b;
            editable.setSpan(c25679j, c25679j.f88296c, editable.length(), 33);
        }
        this.f88283d = null;
    }

    @Override // org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i10, int i11) throws SAXException {
        this.f88280a.characters(cArr, i10, i11);
    }

    @Override // org.xml.sax.ContentHandler
    public final void endDocument() throws SAXException {
        this.f88280a.endDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) throws SAXException {
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1555043537) {
                if (iHashCode != 3453) {
                    if (iHashCode == 3735 && str2.equals("ul")) {
                        m32029a();
                        this.f88282c--;
                        return;
                    }
                } else if (str2.equals("li")) {
                    m32029a();
                    return;
                }
            } else if (str2.equals("annotation")) {
                Editable editable = this.f88281b;
                Object[] spans = editable.getSpans(0, editable.length(), C25676g.class);
                ArrayList arrayList = new ArrayList();
                for (Object obj : spans) {
                    if (editable.getSpanFlags((C25676g) obj) == 17) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C25676g c25676g = (C25676g) arrayList.get(i10);
                    int spanStart = editable.getSpanStart(c25676g);
                    int length = editable.length();
                    editable.removeSpan(c25676g);
                    if (spanStart != length) {
                        editable.setSpan(c25676g, spanStart, length, 33);
                    }
                }
                return;
            }
        }
        this.f88280a.endElement(str, str2, str3);
    }

    @Override // org.xml.sax.ContentHandler
    public final void endPrefixMapping(String str) throws SAXException {
        this.f88280a.endPrefixMapping(str);
    }

    @Override // org.xml.sax.ContentHandler
    public final void ignorableWhitespace(char[] cArr, int i10, int i11) throws SAXException {
        this.f88280a.ignorableWhitespace(cArr, i10, i11);
    }

    @Override // org.xml.sax.ContentHandler
    public final void processingInstruction(String str, String str2) throws SAXException {
        this.f88280a.processingInstruction(str, str2);
    }

    @Override // org.xml.sax.ContentHandler
    public final void setDocumentLocator(Locator locator) {
        this.f88280a.setDocumentLocator(locator);
    }

    @Override // org.xml.sax.ContentHandler
    public final void skippedEntity(String str) throws SAXException {
        this.f88280a.skippedEntity(str);
    }

    @Override // org.xml.sax.ContentHandler
    public final void startDocument() throws SAXException {
        this.f88280a.startDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            Editable editable = this.f88281b;
            if (iHashCode != -1555043537) {
                if (iHashCode != 3453) {
                    if (iHashCode == 3735 && str2.equals("ul")) {
                        m32029a();
                        this.f88282c++;
                        return;
                    }
                } else if (str2.equals("li")) {
                    m32029a();
                    this.f88283d = new C25679j(C25678i.f88287h, this.f88282c, editable.length());
                    return;
                }
            } else if (str2.equals("annotation")) {
                if (attributes != null) {
                    int length = attributes.getLength();
                    for (int i10 = 0; i10 < length; i10++) {
                        String localName = attributes.getLocalName(i10);
                        if (localName == null) {
                            localName = "";
                        }
                        String value = attributes.getValue(i10);
                        String str4 = value != null ? value : "";
                        if (localName.length() > 0 && str4.length() > 0) {
                            int length2 = editable.length();
                            editable.setSpan(new C25676g(localName, str4), length2, length2, 17);
                        }
                    }
                    return;
                }
                return;
            }
        }
        this.f88280a.startElement(str, str2, str3, attributes);
    }

    @Override // org.xml.sax.ContentHandler
    public final void startPrefixMapping(String str, String str2) throws SAXException {
        this.f88280a.startPrefixMapping(str, str2);
    }
}
